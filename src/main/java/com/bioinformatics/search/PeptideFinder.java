package com.bioinformatics.search;

import java.util.List;
import java.util.Map;

/**
 * Common interface for all peptide search implementations.
 */
public interface PeptideFinder {
    /**
     * Finds all occurrences of the given peptides in the protein sequence.
     * 
     * @param protein The protein sequence (A-Z).
     * @param peptides The list of peptides to search for (each length 8).
     * @return A map where keys are peptides and values are lists of starting positions (0-indexed).
     */
    Map<String, List<Integer>> find(String protein, List<String> peptides);
    
    /**
     * Returns the name of the approach for reporting.
     */
    String getName();
}
