package com.fasttrack.utils.converters.json;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.databind.module.SimpleModule;

import java.io.IOException;
import java.util.Date;

public class DateAsLongModule extends SimpleModule {
    public DateAsLongModule() {
        addSerializer(Date.class, new JsonSerializer<Date>() {
            @Override
            public void serialize(Date date, JsonGenerator gen, SerializerProvider serializers) throws IOException {
                gen.writeNumber(date == null ? null : date.getTime());
            }
        });

        addDeserializer(Date.class, new JsonDeserializer<Date>() {
            @Override
            public Date deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
                Long value = p.getLongValue();
                return value == null ? null : new Date(value);
            }
        });
    }
}
