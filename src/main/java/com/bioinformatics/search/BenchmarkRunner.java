package com.bioinformatics.search;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BenchmarkRunner {
    private static final int K = 8;
    private static final Random RANDOM = new Random(42);

    public static void main(String[] args) {
        int proteinLength = 10_000;
        int[] librarySizes = { 10_000, 50_000, 100_000 };

        System.out.println("Peptide Search Benchmark\n");

        for (int m : librarySizes) {
            System.out.println("Benchmarking Library Size: " + m);
            runBenchmark(proteinLength, m);
            System.out.println();
        }
    }

    private static void runBenchmark(int n, int m) {
        String protein = generateProtein(n);
        List<String> library = generateLibrary(m);

        PeptideFinder[] finders = {
                new BruteForceFinder(),
                new StringMapFinder(),
                new LongMapFinder(),
                new BinarySearchFinder()
        };

        for (PeptideFinder finder : finders) {
            // Warm-up
            for (int i = 0; i < 2; i++) {
                finder.find(protein, library.subList(0, Math.min(50, m)));
            }

            System.gc();
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
            }

            long startMem = getUsedMemory();
            long startTime = System.nanoTime();

            finder.find(protein, library);

            long endTime = System.nanoTime();
            long endMem = getUsedMemory();

            double durationMs = (endTime - startTime) / 1_000_000.0;
            double usedMemMb = (endMem - startMem) / (1024.0 * 1024.0);

            System.out.println(finder.getName() + ": " + String.format("%.2f", durationMs) + " ms, "
                    + String.format("%.2f", usedMemMb) + " MB");
        }
    }

    private static String generateProtein(int n) {
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            sb.append((char) ('A' + RANDOM.nextInt(26)));
        }
        return sb.toString();
    }

    private static List<String> generateLibrary(int m) {
        List<String> library = new ArrayList<>(m);
        for (int i = 0; i < m; i++) {
            StringBuilder sb = new StringBuilder(K);
            for (int j = 0; j < K; j++) {
                sb.append((char) ('A' + RANDOM.nextInt(26)));
            }
            library.add(sb.toString());
        }
        return library;
    }

    private static long getUsedMemory() {
        return Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
    }
}
