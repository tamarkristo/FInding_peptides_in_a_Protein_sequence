package com.bioinformatics.search;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Approach 1: Brute-Force String Comparison.
 * Complexity: O(M * N * K)
 */
public class BruteForceFinder implements PeptideFinder {
    @Override
    public Map<String, List<Integer>> find(String protein, List<String> peptides) {
        Map<String, List<Integer>> results = new HashMap<>();
        int n = protein.length();
        int k = 8;

        for (String peptide : peptides) {
            List<Integer> positions = new ArrayList<>();
            for (int i = 0; i <= n - k; i++) {
                boolean match = true;
                for (int j = 0; j < k; j++) {
                    if (protein.charAt(i + j) != peptide.charAt(j)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    positions.add(i);
                }
            }
            if (!positions.isEmpty()) {
                results.put(peptide, positions);
            }
        }
        return results;
    }

    @Override
    public String getName() {
        return "Brute-Force String Comparison";
    }
}
