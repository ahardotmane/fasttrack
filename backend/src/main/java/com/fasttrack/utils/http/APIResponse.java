package com.fasttrack.utils.http;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@Getter
public class APIResponse<T> {
    private static final Logger logger = LoggerFactory.getLogger(APIResponse.class);
    private static final ObjectMapper mapper = new ObjectMapper();

    static {
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }
    private Integer status;
    private String bodyAsString;
    private T body;
    private boolean convertable = false;
    static APIResponse FAILED_RESPONSE = new APIResponse<>("",0,null);

    public static <T> APIResponse<T> from(CloseableHttpResponse response,Class<T> classType) throws IOException {
        return new APIResponse<>(EntityUtils.toString(response.getEntity()),response.getStatusLine().getStatusCode(),classType);
    }

    public APIResponse(String body,Integer status,Class<T> classType){
        this.bodyAsString = body;
        this.status = status;
        try {
            if(classType==null||classType.equals(String.class))
                return;
            this.body = mapper.reader().forType(classType).readValue(body);
            this.convertable = true;
        }catch (Throwable e){
            logger.warn("Could not convert string to {} object {}",body,classType.getName());
            e.printStackTrace();
            this.convertable = false;
        }
    }

    public void convertAgain(TypeReference<?> typeReference){
        try {
            this.body = mapper.reader().forType(typeReference).readValue(this.bodyAsString);
            this.convertable = true;
        }catch (Throwable e){
            logger.warn("Could not convert string to {} object {}",body,typeReference);
            e.printStackTrace();
            this.convertable = false;
        }
    }

    public boolean isSuccess(){
        return status>199&&status<300;
    }

    public <G> G convertTo(Class<G> alternative) throws Exception{
        try {
            return mapper.readValue(this.bodyAsString,alternative);
        }
        catch (Throwable e){
            throw e;
        }
    }

    public static ObjectMapper getMapper() {
        return mapper;
    }
}
