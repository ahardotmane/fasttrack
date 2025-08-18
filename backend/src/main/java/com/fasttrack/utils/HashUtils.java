package com.fasttrack.utils;

import lombok.experimental.UtilityClass;

import java.security.SecureRandom;

@UtilityClass
public class HashUtils {
    private static final SecureRandom random = new SecureRandom();

    public static String generate6DigitCode() {
        int number = random.nextInt(1_000_000); // range: 0 to 999999
        return String.format("%06d", number);  // zero-padded to 6 digits
    }
}
