package com.fasttrack.utils;

import lombok.experimental.UtilityClass;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

@UtilityClass
public class CompressUtils {
    public byte[] compressJson(byte[] data)  {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try (GZIPOutputStream gzipOutputStream = new GZIPOutputStream(byteArrayOutputStream)) {
            gzipOutputStream.write(data);
        } catch (IOException e) {
            return data;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String decompressJson(byte[] compressedData) {
        try (
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(compressedData);
                GZIPInputStream gzipInputStream = new GZIPInputStream(byteArrayInputStream);
                InputStreamReader inputStreamReader = new InputStreamReader(gzipInputStream, StandardCharsets.UTF_8);
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader)
        ) {
            StringBuilder outStr = new StringBuilder();
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                outStr.append(line);
            }
            return outStr.toString();
        } catch (IOException e) {
            return new String(compressedData, StandardCharsets.UTF_8);
        }
    }
}
