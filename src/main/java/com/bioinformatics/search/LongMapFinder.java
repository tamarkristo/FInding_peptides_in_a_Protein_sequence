package com.bioinformatics.search;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Approach 3: HashMap with Encoded K-mers.
 * Complexity: O(N + M) (ignoring constant factors of encoding)
 */
public class LongMapFinder implements PeptideFinder {
    @Override
    public Map<String, List<Integer>> find(String protein, List<String> peptides) {
        Map<Long, List<Integer>> encodedMap = new HashMap<>();
        int n = protein.length();
        int k = 8;

        // Pre-index the protein using sliding window encoding optimization
        if (n >= k) {
            for (int i = 0; i <= n - k; i++) {
                String kmer = protein.substring(i, i + k);
                try {
                    long encoded = PeptideEncoding.encode(kmer);
                    encodedMap.computeIfAbsent(encoded, x -> new ArrayList<>()).add(i);
                } catch (IllegalArgumentException e) {
                    // Skip invalid characters if any (shouldn't happen with valid protein)
                }
            }
        }

        // Perform lookups
        Map<String, List<Integer>> results = new HashMap<>();
        for (String peptide : peptides) {
            try {
                long encoded = PeptideEncoding.encode(peptide);
                List<Integer> positions = encodedMap.get(encoded);
                if (positions != null) {
                    results.put(peptide, new ArrayList<>(positions));
                }
            } catch (IllegalArgumentException e) {
                // Invalid peptide string - skip
            }
        }
        return results;
    }

    @Override
    public String getName() {
        return "HashMap with Encoded K-mers";
    }
}
