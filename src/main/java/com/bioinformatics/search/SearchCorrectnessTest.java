package com.bioinformatics.search;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class SearchCorrectnessTest {
    public static void main(String[] args) {
        String protein = "ABCDEFGHABCDEFGHZZZZZZZZABCDEFGH";
        List<String> peptides = Arrays.asList("ABCDEFGH", "ZZZZZZZZ", "HABCDEFG", "NOTFOUND");

        PeptideFinder[] finders = {
                new BruteForceFinder(),
                new StringMapFinder(),
                new LongMapFinder(),
                new BinarySearchFinder()
        };

        boolean allPassed = true;
        Map<String, List<Integer>> expected = null;

        for (PeptideFinder finder : finders) {
            System.out.println("Testing: " + finder.getName());
            Map<String, List<Integer>> results = finder.find(protein, peptides);

            // Normalize for comparison
            Map<String, List<Integer>> sortedResults = new TreeMap<>(results);

            if (expected == null) {
                expected = sortedResults;
                System.out.println("  Baseline established.");
            } else {
                if (expected.equals(sortedResults)) {
                    System.out.println("  PASSED");
                } else {
                    System.out.println("  FAILED!");
                    System.out.println("  Expected: " + expected);
                    System.out.println("  Found:    " + sortedResults);
                    allPassed = false;
                }
            }
        }

        if (allPassed) {
            System.out.println("\nALL TESTS PASSED SUCCESSFULLY!");
        } else {
            System.out.println("\nSOME TESTS FAILED!");
            System.exit(1);
        }
    }
}
