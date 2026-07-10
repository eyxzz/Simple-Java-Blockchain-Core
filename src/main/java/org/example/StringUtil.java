package org.example;

import java.security.MessageDigest;

/**
 * Created by Jeicy Ellen
 * This utility class provides the SHA-256 algorithm for generating block signatures.
 */
public class StringUtil {

    // Applies SHA256 to a string and returns the result as a hexadecimal string.
    public static String applySha256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            // Applies hash to our input
            byte[] hash = digest.digest(input.getBytes("UTF-8"));

            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}