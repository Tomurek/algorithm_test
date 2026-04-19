package tests;

import java.util.*;

/**
 * Test runner that orchestrates execution of all algorithm tests.
 * Collects results and prints formatted ASCII summary table.
 */
public class TestRunner {

    private static List<TestResult> allResults = new ArrayList<>();

    /**
     * Main entry point - runs all tests and prints summary
     */
    public static void runAllTests() {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║         ALGORITHM TEST SUITE - Binary Search & Jump Search     ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println();

        // Run Binary Search tests
        System.out.println("► Executing BinarySearch tests...");
        runBinarySearchTests();
        
        System.out.println();

        // Run Jump Search tests
        System.out.println("► Executing JumpSearch tests...");
        runJumpSearchTests();

        System.out.println();
        System.out.println();

        // Print summary
        printSummary();
    }

    /**
     * Runs all BinarySearch tests
     */
    private static void runBinarySearchTests() {
        BinarySearchTest bst = new BinarySearchTest();

        // Main path tests
        allResults.add(bst.testMainPath_ElementAtStart());
        allResults.add(bst.testMainPath_ElementAtMiddle());
        allResults.add(bst.testMainPath_ElementAtEnd());
        allResults.add(bst.testMainPath_ElementNotFound());
        allResults.add(bst.testMainPath_SingleElementFound());
        allResults.add(bst.testMainPath_SingleElementNotFound());
        allResults.add(bst.testMainPath_EmptyArray());

        // Corner case tests
        allResults.add(bst.testCornerCase_DuplicateElements());
        allResults.add(bst.testCornerCase_DuplicateElementsLeftmost());
        allResults.add(bst.testCornerCase_AllElementsIdentical());
        allResults.add(bst.testCornerCase_NegativeNumbers());
        allResults.add(bst.testCornerCase_MixedPositiveNegative());
        allResults.add(bst.testCornerCase_LargeNumbers());
        allResults.add(bst.testCornerCase_NullArray());

        // Performance tests
        allResults.add(bst.testPerformance_1KElements());
        allResults.add(bst.testPerformance_10KElements());
        allResults.add(bst.testPerformance_100KElements());
        allResults.add(bst.testPerformance_ElementNotFoundWorstCase());
    }

    /**
     * Runs all JumpSearch tests
     */
    private static void runJumpSearchTests() {
        JumpSearchTest jst = new JumpSearchTest();

        // Main path tests
        allResults.add(jst.testMainPath_ElementAtStart());
        allResults.add(jst.testMainPath_ElementAtMiddle());
        allResults.add(jst.testMainPath_ElementAtEnd());
        allResults.add(jst.testMainPath_ElementNotFound());
        allResults.add(jst.testMainPath_SingleElementFound());
        allResults.add(jst.testMainPath_SingleElementNotFound());
        allResults.add(jst.testMainPath_EmptyArray());

        // Corner case tests
        allResults.add(jst.testCornerCase_DuplicateElements());
        allResults.add(jst.testCornerCase_AllElementsIdentical());
        allResults.add(jst.testCornerCase_NegativeNumbers());
        allResults.add(jst.testCornerCase_MixedPositiveNegative());
        allResults.add(jst.testCornerCase_LargeNumbers());
        allResults.add(jst.testCornerCase_NullArray());
        allResults.add(jst.testCornerCase_IsSortedValidation());

        // Performance tests
        allResults.add(jst.testPerformance_1KElements());
        allResults.add(jst.testPerformance_10KElements());
        allResults.add(jst.testPerformance_100KElements());
        allResults.add(jst.testPerformance_ElementNotFoundWorstCase());
        allResults.add(jst.testPerformance_JumpSizeCalculation());
    }

    /**
     * Prints ASCII formatted summary table
     */
    private static void printSummary() {
        // Collect statistics
        Map<String, TestStats> stats = new HashMap<>();
        for (TestResult result : allResults) {
            String algo = result.getAlgorithmName();
            stats.putIfAbsent(algo, new TestStats());
            stats.get(algo).add(result);
        }

        // Count totals
        int totalTests = allResults.size();
        int passedTests = (int) allResults.stream().filter(TestResult::isPassed).count();
        int failedTests = totalTests - passedTests;

        // Print header
        System.out.println("╔══════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                            TEST RESULTS SUMMARY                                    ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════════════════════╝");
        System.out.println();

        // Print algorithm stats
        System.out.println("┌─ Algorithm Statistics ──────────────────────────────────────────────────────────────┐");
        for (String algo : new TreeSet<>(stats.keySet())) {
            TestStats ts = stats.get(algo);
            System.out.printf(
                    "  %-20s │  Total: %3d  │  Passed: %3d  │  Failed: %3d  │  Avg Time: %6.2f ms%n",
                    algo,
                    ts.total,
                    ts.passed,
                    ts.failed,
                    ts.getAverageTime()
            );
        }
        System.out.println("└─────────────────────────────────────────────────────────────────────────────────────┘");
        System.out.println();

        // Print detailed results table
        System.out.println("┌─ Detailed Test Results ─────────────────────────────────────────────────────────────┐");
        System.out.println("│");
        System.out.println(String.format("│  %-18s │ %-45s │ %-7s │ %8s │", 
                "Algorithm", "Test Name", "Status", "Time(ms)"));
        System.out.println("│  " + "─".repeat(18) + "─┼─" + "─".repeat(45) + "─┼─" + "─".repeat(7) + "─┼─" + "─".repeat(8) + "─│");

        for (TestResult result : allResults) {
            String status = result.isPassed() ? "✓ PASS" : "✗ FAIL";
            if (!result.isPassed()) {
                // Print failed test with error message
                System.out.println(String.format(
                        "│  %-18s │ %-45s │ %-7s │ %8.2f │",
                        result.getAlgorithmName(),
                        truncateString(result.getTestName(), 45),
                        status,
                        result.getDurationMsWithPrecision()
                ));
                System.out.println("│    └─ Error: " + truncateString(result.getErrorMessage(), 68) + "");
            } else {
                System.out.println(String.format(
                        "│  %-18s │ %-45s │ %-7s │ %8.2f │",
                        result.getAlgorithmName(),
                        truncateString(result.getTestName(), 45),
                        status,
                        result.getDurationMsWithPrecision()
                ));
            }
        }
        System.out.println("│");
        System.out.println("└─────────────────────────────────────────────────────────────────────────────────────┘");
        System.out.println();

        // Print overall summary
        System.out.println("╔══════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.printf("║  Total Tests: %3d  │  Passed: %3d (%5.1f%%)  │  Failed: %3d (%5.1f%%)  %27s║%n",
                totalTests,
                passedTests,
                (totalTests > 0 ? (passedTests * 100.0 / totalTests) : 0),
                failedTests,
                (totalTests > 0 ? (failedTests * 100.0 / totalTests) : 0),
                ""
        );
        System.out.println("╚══════════════════════════════════════════════════════════════════════════════════════╝");
        System.out.println();

        // Performance comparison
        printPerformanceComparison();

        // Result indicator
        System.out.println();
        if (failedTests == 0) {
            System.out.println("  ✓ ALL TESTS PASSED!");
        } else {
            System.out.println("  ✗ SOME TESTS FAILED - Check error messages above");
        }
    }

    /**
     * Prints performance comparison between algorithms for different array sizes
     */
    private static void printPerformanceComparison() {
        Map<String, Double> binaryTimes = new HashMap<>();
        Map<String, Double> jumpTimes = new HashMap<>();

        // Extract performance test results
        for (TestResult result : allResults) {
            if (!result.isPassed() || !result.getTestName().contains("Performance")) {
                continue;
            }

            String testName = result.getTestName();
            double duration = result.getDurationMsWithPrecision();

            if (testName.contains("1KElements")) {
                if (result.getAlgorithmName().equals("BinarySearch")) {
                    binaryTimes.put("1K", duration);
                } else {
                    jumpTimes.put("1K", duration);
                }
            } else if (testName.contains("10KElements")) {
                if (result.getAlgorithmName().equals("BinarySearch")) {
                    binaryTimes.put("10K", duration);
                } else {
                    jumpTimes.put("10K", duration);
                }
            } else if (testName.contains("100KElements")) {
                if (result.getAlgorithmName().equals("BinarySearch")) {
                    binaryTimes.put("100K", duration);
                } else {
                    jumpTimes.put("100K", duration);
                }
            }
        }

        // Print comparison table
        if (!binaryTimes.isEmpty() && !jumpTimes.isEmpty()) {
            System.out.println("╔══════════════════════════════════════════════════════════════════════════════════════╗");
            System.out.println("║                        PERFORMANCE COMPARISON                                      ║");
            System.out.println("╚══════════════════════════════════════════════════════════════════════════════════════╝");
            System.out.println();

            System.out.println("┌─ Execution Time by Array Size ──────────────────────────────────────────────────────┐");
            System.out.println("│");
            System.out.println(String.format("│  %-15s │ %-18s │ %-18s │ %-18s │",
                    "Array Size", "BinarySearch (ms)", "JumpSearch (ms)", "Difference"));
            System.out.println("│  " + "─".repeat(15) + "─┼─" + "─".repeat(18) + "─┼─" + "─".repeat(18) + "─┼─" + "─".repeat(18) + "─│");

            String[] sizes = {"1K", "10K", "100K"};
            for (String size : sizes) {
                if (binaryTimes.containsKey(size) && jumpTimes.containsKey(size)) {
                    double bTime = binaryTimes.get(size);
                    double jTime = jumpTimes.get(size);
                    double diff = jTime - bTime;
                    String diffStr = String.format("%+.2f ms", diff);
                    String winner = diff < 0 ? "JS" : "BS";

                    System.out.println(String.format(
                            "│  %-15s │ %18.2f │ %18.2f │ %16s [%s] │",
                            size, bTime, jTime, diffStr, winner));
                }
            }
            System.out.println("│");
            System.out.println("└─────────────────────────────────────────────────────────────────────────────────────┘");
        }
    }

    /**
     * Truncates string to specified length
     */
    private static String truncateString(String str, int maxLength) {
        if (str == null) return "";
        if (str.length() <= maxLength) return str;
        return str.substring(0, maxLength - 3) + "...";
    }

    /**
     * Inner class to hold algorithm statistics
     */
    private static class TestStats {
        int total = 0;
        int passed = 0;
        int failed = 0;
        double totalTime = 0;

        void add(TestResult result) {
            total++;
            if (result.isPassed()) {
                passed++;
                totalTime += result.getDurationMsWithPrecision();
            } else {
                failed++;
            }
        }

        double getAverageTime() {
            return passed > 0 ? totalTime / passed : 0;
        }
    }
}
