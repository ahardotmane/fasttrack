package com.fasttrack.services.imp;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasttrack.exceptions.EntityNotFoundException;
import com.fasttrack.exceptions.GenericApplicationException;
import com.fasttrack.exceptions.ValidationException;
import com.fasttrack.models.BaseUploadModel;
import com.fasttrack.models.r2objects.VersionedData;
import com.fasttrack.parameters.R2Params;
import com.fasttrack.services.SettingsService;
import com.fasttrack.utils.JSONConverter;
import com.fasttrack.utils.services.CloudflareR2Service;
import com.fasttrack.utils.services.LocaleService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.model.NoSuchKeyException;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SettingsServiceImp implements SettingsService {
    private final CloudflareR2Service r2Service;
    private final R2Params r2Params;
    private final Logger logger = LoggerFactory.getLogger(SettingsServiceImp.class);


    @Override
    public VersionedData<Map<String, Object>> saveSettings(VersionedData<Map<String, Object>> input) {
        try{
            VersionedData<Map<String, Object>> oldData = getSettings();
            if(oldData.getVersion()>input.getVersion())
                throw new ValidationException("outdated.data");
        }catch (EntityNotFoundException e){
            logger.info("We are building settings for first time.");
        }
        finally {
            input.setVersion(System.currentTimeMillis());
        }
        String dataAsJson;
        try {
            dataAsJson = JSONConverter.stringify(input);
        } catch (JsonProcessingException e) {
            dataAsJson = null;
            logger.error("Could not parse object VersionedData: {}",e.getMessage());
        }
        if(dataAsJson==null)
            throw new GenericApplicationException();
        byte[] data = dataAsJson.getBytes();
        BaseUploadModel request = BaseUploadModel.builder()
                .contentType("application/json")
                .contentLength(data.length)
                .name(r2Params.getSettingsFilename())
                .path("")
                .flow(new ByteArrayInputStream(data))
                .build();
        r2Service.uploadFile(request,r2Params.getBucketName());
        return getSettings();
    }

    @Override
    public VersionedData<Map<String, Object>> getSettings() {
        byte[] rawData;
        try {
            rawData = r2Service.getFileContent(r2Params.getBucketName(),r2Params.getSettingsFilename());
        }catch (NoSuchKeyException e){
            throw new EntityNotFoundException("no.settings.found");
        }
        if(rawData==null)
            throw new GenericApplicationException();
        try {
            return JSONConverter.convertToJSON(new String(rawData, StandardCharsets.UTF_8), new TypeReference<>() {});
        } catch (JsonProcessingException e) {
            throw new GenericApplicationException(e);
        }
    }

    @Override
    public Map<String, String> getSettingsPublic() {
        Map<String, Object> rawData = getSettings().getData();
        Map<String, String> result = new HashMap<>();
        for (Map.Entry<String, Object> entry : rawData.entrySet()) {
            if (entry.getValue() instanceof Map<?, ?> valueMap) {
                Object value = valueMap.get("value");
                result.put(entry.getKey(), ""+value);
            }
        }
        return result;
    }
}
