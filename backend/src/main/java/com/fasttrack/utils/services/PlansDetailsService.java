package com.fasttrack.utils.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasttrack.exceptions.EntityNotFoundException;
import com.fasttrack.exceptions.GenericApplicationException;
import com.fasttrack.models.r2objects.PlanDescription;
import com.fasttrack.parameters.R2Params;
import com.fasttrack.utils.JSONConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.model.NoSuchKeyException;

import java.nio.charset.StandardCharsets;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PlansDetailsService {
    private final CloudflareR2Service r2Service;
    private final R2Params r2Params;

    public Map<String, PlanDescription> getPlansDetails(){
        byte[] rawData;
        try {
            rawData = r2Service.getFileContent(r2Params.getBucketName(),r2Params.getPlansFilename());
        }catch (NoSuchKeyException e){
            throw new EntityNotFoundException("no.plans.found");
        }
        if(rawData==null)
            throw new GenericApplicationException();
        try {
            Map<String,Map<String,PlanDescription>> data = JSONConverter.convertToJSON(new String(rawData, StandardCharsets.UTF_8), new TypeReference<>() {});
            String currentLang = LocaleContextHolder.getLocale().getLanguage();
            if(data.containsKey(currentLang))
                return data.get(currentLang);
            return null;
        } catch (JsonProcessingException e) {
            throw new GenericApplicationException(e);
        }
    }
}
