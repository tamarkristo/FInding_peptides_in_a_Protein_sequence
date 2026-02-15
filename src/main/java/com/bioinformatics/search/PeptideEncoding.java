package com.bioinformatics.search;

/**
 * Utility for encoding 8-character String peptides (A-Z) into 64-bit long values.
 * Since we have 26 letters, we can use 5 bits per character (2^5 = 32 covers 26).
 * 8 characters * 5 bits = 40 bits, which fits easily into a 64-bit long.
 */
public class PeptideEncoding {
    private static final int BITS_PER_CHAR = 5;

    /**
     * Encodes an 8-character string into a long.
     */
    public static long encode(String peptide) {
        if (peptide == null || peptide.length() != 8) {
            throw new IllegalArgumentException("Peptide must be exactly 8 characters long");
        }
        long encoded = 0;
        for (int i = 0; i < 8; i++) {
            char c = peptide.charAt(i);
            int value = c - 'A'; // 0 to 25
            if (value < 0 || value >= 26) {
                throw new IllegalArgumentException("Peptide must contain only uppercase letters A-Z: " + c);
            }
            encoded = (encoded << BITS_PER_CHAR) | (value & 0x1F);
        }
        return encoded;
    }

    /**
     * Decodes a long back into an 8-character string (if needed for reporting).
     */
    public static String decode(long encoded) {
        StringBuilder sb = new StringBuilder(8);
        for (int i = 0; i < 8; i++) {
            int value = (int) ((encoded >> (BITS_PER_CHAR * (7 - i))) & 0x1F);
            sb.append((char) ('A' + value));
        }
        return sb.toString();
    }
}
