package com.fasttrack.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.experimental.UtilityClass;

@UtilityClass
public class JSONConverter {
    private static final ObjectMapper mapper = new ObjectMapper();

    static {
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    public static ObjectMapper getMapper() {
        return mapper;
    }

    public <T> T convertToJSON(String json, Class<T> type) throws JsonProcessingException {
        return mapper.readValue(json,type);
    }

    public <T> T convertToJSON(String json, TypeReference<T> reference) throws JsonProcessingException {
        return mapper.readValue(json,reference);
    }

    public String stringify(Object obj) throws JsonProcessingException {
        return mapper.writeValueAsString(obj);
    }

    public String stringifyPrettu(Object obj) throws JsonProcessingException {
        return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
    }
}
