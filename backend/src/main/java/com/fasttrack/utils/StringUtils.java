package com.fasttrack.utils;


import jakarta.annotation.Nullable;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.regex.Pattern;

public class StringUtils {
    private StringUtils()
    {

    }

    public static String concatNames(String firstName,String lastName){
        String out = "";
        if(firstName != null && !firstName.isEmpty()){
            out += firstName;
        }
        if(!out.isEmpty()) out+=" ";
        if(lastName != null && !lastName.isEmpty()){
            out += lastName;
        }
        return out;
    }

    public static boolean equalsNonNull(String str1,String str2){
        if(str1==null || str2==null)
            return false;
        return str1.equals(str2);
    }

    public static boolean equals(String str1,String str2){
        if(str1==null)
            return str2==null?true:false;
        return str1.equals(str2);
    }

    public static boolean equalsWithTrim(String str1,String str2){
        return equals(str1!=null?str1.trim():null,str2!=null?str2.trim():null);
    }

    public static String splitCamelCase(String s) {
        if(s==null)
            return null;
        return firstLetterUpper(
                s.replaceAll(
                String.format("%s|%s|%s",
                        "(?<=[A-Z])(?=[A-Z][a-z])",
                        "(?<=[^A-Z])(?=[A-Z])",
                        "(?<=[A-Za-z])(?=[^A-Za-z])"
                ),
                " "
            ));
    }

    public static String toTitleCase(String s)
    {
        return firstLetterUpper(s!=null?s.toLowerCase():null);
    }

    public static String firstLetterUpper(String s)
    {
        if(s==null)
            return null;
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }

    public static boolean isNotEmpty(Object obj)
    {
        return obj!=null && org.apache.commons.lang3.StringUtils.isNotEmpty(obj.toString())
                && !obj.toString().equals("null");
    }

    public static String ofValue(Object obj)
    {
        if(obj==null)
            return null;
        return obj.toString();
    }

    public static String randomString(int length)
    {
        int leftLimit = 97;
        int rightLimit = 122;
        Random random = new Random();
        return random.ints(leftLimit, rightLimit + 1)
                .limit(length)
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();
    }

    @Nullable
    public static List<String> getBetweenStrings(String str,String open,String close)
    {
        String[] arr = org.apache.commons.lang3.StringUtils.substringsBetween(str,open,close);
        if(arr==null)
            return null;
        return Arrays.asList(arr);
    }

    public static boolean isObjectEmpty(Object obj){
        return obj==null||!isNotEmpty(obj.toString());
    }

    public static <T> T ifNull(T value,T defaultValue){
        if(value==null)
            return defaultValue;
        return value;
    }

    public static boolean isEmpty(String str){
        return str==null||"".equals(str);
    }

    public static boolean isEmptyTrim(String str){
        return str==null||"".equals(str.trim());
    }

    public static String getLastPart(String input, String delimiter) {
        if (input == null || delimiter == null || !input.contains(delimiter)) {
            return input;
        }
        String[] parts = input.split(Pattern.quote(delimiter));
        return parts[parts.length - 1];
    }

    public static String removeFirstPart(String input, String delimiter) {
        if (input == null || delimiter == null || !input.contains(delimiter)) {
            return input;
        }
        String[] parts = input.split(Pattern.quote(delimiter), 2);
        return parts.length > 1 ? parts[1] : "";
    }
}
