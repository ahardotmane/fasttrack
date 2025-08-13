package com.fasttrack.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasttrack.utils.converters.json.DateAsLongModule;
import com.fasttrack.utils.converters.json.DateToLongSerializer;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Date;

@Configuration
public class JacksonConfig {
    @Bean
    public Jackson2ObjectMapperBuilderCustomizer jsonCustomizer() {
        return builder -> {
            SimpleModule dateAsLongModule = new SimpleModule();
            dateAsLongModule.addSerializer(Date.class, new DateToLongSerializer());
            builder.modules(dateAsLongModule);
        };
    }
}
