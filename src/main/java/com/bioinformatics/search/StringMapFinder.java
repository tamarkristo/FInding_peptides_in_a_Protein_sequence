package com.bioinformatics.search;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Approach 2: HashMap with String K-mers.
 * Complexity: O(N * K + M * K)
 */
public class StringMapFinder implements PeptideFinder {
    @Override
    public Map<String, List<Integer>> find(String protein, List<String> peptides) {
        Map<String, List<Integer>> kmerMap = new HashMap<>();
        int n = protein.length();
        int k = 8;

        // Pre-index the protein
        for (int i = 0; i <= n - k; i++) {
            String kmer = protein.substring(i, i + k);
            kmerMap.computeIfAbsent(kmer, x -> new ArrayList<>()).add(i);
        }

        // Perform lookups
        Map<String, List<Integer>> results = new HashMap<>();
        for (String peptide : peptides) {
            List<Integer> positions = kmerMap.get(peptide);
            if (positions != null) {
                results.put(peptide, new ArrayList<>(positions));
            }
        }
        return results;
    }

    @Override
    public String getName() {
        return "HashMap with String K-mers";
    }
}
