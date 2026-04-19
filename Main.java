import tests.TestRunner;

/**
 * Main entry point for Algorithm Test Suite.
 * Runs complete test suite for Binary Search and Jump Search algorithms.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println();
        System.out.println("═══════════════════════════════════════════════════════════════════════════════════════");
        System.out.println("                    ALGORITHM TEST SUITE - STARTUP");
        System.out.println("═══════════════════════════════════════════════════════════════════════════════════════");
        System.out.println();

        try {
            long startTime = System.currentTimeMillis();

            // Run all tests
            TestRunner.runAllTests();

            long endTime = System.currentTimeMillis();
            long totalDuration = endTime - startTime;

            System.out.println();
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════");
            System.out.printf("Total execution time: %d ms%n", totalDuration);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════");
            System.out.println();

        } catch (Exception e) {
            System.err.println("FATAL ERROR during test execution:");
            e.printStackTrace();
            System.exit(1);
        }
    }
}
