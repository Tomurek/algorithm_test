package tests;

/**
 * Data class for storing individual test results.
 * Immutable POJO for test metadata and outcome.
 */
public class TestResult {
    private final String algorithmName;
    private final String testName;
    private final boolean passed;
    private final long durationNs;
    private final String errorMessage;

    /**
     * Creates a successful test result.
     * 
     * @param algorithmName name of the algorithm being tested
     * @param testName descriptive name of the test
     * @param durationNs execution time in nanoseconds
     */
    public TestResult(String algorithmName, String testName, long durationNs) {
        this.algorithmName = algorithmName;
        this.testName = testName;
        this.passed = true;
        this.durationNs = durationNs;
        this.errorMessage = null;
    }

    /**
     * Creates a failed test result with error message.
     * 
     * @param algorithmName name of the algorithm being tested
     * @param testName descriptive name of the test
     * @param durationNs execution time in nanoseconds
     * @param errorMessage description of the failure
     */
    public TestResult(String algorithmName, String testName, long durationNs, String errorMessage) {
        this.algorithmName = algorithmName;
        this.testName = testName;
        this.passed = false;
        this.durationNs = durationNs;
        this.errorMessage = errorMessage;
    }

    // Getters
    public String getAlgorithmName() {
        return algorithmName;
    }

    public String getTestName() {
        return testName;
    }

    public boolean isPassed() {
        return passed;
    }

    public long getDurationMs() {
        return durationNs / 1_000_000;
    }

    public double getDurationMsWithPrecision() {
        return durationNs / 1_000_000.0;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    @Override
    public String toString() {
        return String.format("TestResult{%s::%s [%s] %.3f ms%s}",
                algorithmName,
                testName,
                passed ? "PASS" : "FAIL",
                getDurationMsWithPrecision(),
                errorMessage != null ? " Error: " + errorMessage : "");
    }
}
