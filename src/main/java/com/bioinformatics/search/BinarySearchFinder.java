package com.bioinformatics.search;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Approach 4: Sorting + Binary Search on Encoded Data.
 * Complexity: O(M log M + N log M)
 */
public class BinarySearchFinder implements PeptideFinder {
    @Override
    public Map<String, List<Integer>> find(String protein, List<String> peptides) {
        int m = peptides.size();
        long[] library = new long[m];
        String[] originalPeptides = new String[m];

        // 1. Encode all peptides
        for (int i = 0; i < m; i++) {
            originalPeptides[i] = peptides.get(i);
            library[i] = PeptideEncoding.encode(originalPeptides[i]);
        }

        // 2. Sort the encoded library
        Arrays.sort(library);

        int n = protein.length();
        int k = 8;

        // We use a Map to collect positions for each encoded value found in the
        // protein.
        // This allows us to report results "for each peptide" as required.
        Map<Long, List<Integer>> posMap = new HashMap<>();

        for (int i = 0; i <= n - k; i++) {
            String kmer = protein.substring(i, i + k);
            long encoded = PeptideEncoding.encode(kmer);

            // Binary search in the sorted library
            if (Arrays.binarySearch(library, encoded) >= 0) {
                posMap.computeIfAbsent(encoded, x -> new ArrayList<>()).add(i);
            }
        }

        // To report results by peptide, we need to store positions for each peptide.
        Map<String, List<Integer>> results = new HashMap<>();

        // Map back to the original peptides provided in the library
        for (String p : peptides) {
            long enc = PeptideEncoding.encode(p);
            if (posMap.containsKey(enc)) {
                // Return a copy of the positions for this specific peptide
                results.put(p, new ArrayList<>(posMap.get(enc)));
            }
        }

        return results;
    }

    @Override
    public String getName() {
        return "Sorting + Binary Search";
    }
}
