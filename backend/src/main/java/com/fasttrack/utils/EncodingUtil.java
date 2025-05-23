package com.fasttrack.utils;

import lombok.experimental.UtilityClass;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@UtilityClass
public class EncodingUtil {
    public String decodeURIComponent(String s)
    {
        if (s == null)
        {
            return null;
        }

        String result = null;

        result = URLDecoder.decode(s, StandardCharsets.UTF_8);

        return result;
    }

    public String encodeURIComponent(String s)
    {
        String result = null;

        result = URLEncoder.encode(s, StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20")
                .replaceAll("\\%21", "!")
                .replaceAll("\\%27", "'")
                .replaceAll("\\%28", "(")
                .replaceAll("\\%29", ")")
                .replaceAll("\\%7E", "~");

        return result;
    }
}
