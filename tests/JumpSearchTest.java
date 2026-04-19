package tests;

import algorithms.JumpSearch;

/**
 * Comprehensive test suite for Jump Search algorithm.
 * Tests main execution paths, corner cases, and performance.
 * Jump size: k = √n
 */
public class JumpSearchTest {

    // ============ MAIN EXECUTION PATHS (Happy Paths) ============

    /**
     * Test: Element found at start of array
     */
    public TestResult testMainPath_ElementAtStart() {
        long startTime = System.nanoTime();
        try {
            int[] array = {1, 3, 5, 7, 9, 11, 13};
            int result = JumpSearch.search(array, 1);

            assert result == 0 : "Expected index 0, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testMainPath_ElementAtStart",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testMainPath_ElementAtStart", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Element found in middle of array
     */
    public TestResult testMainPath_ElementAtMiddle() {
        long startTime = System.nanoTime();
        try {
            int[] array = {1, 3, 5, 7, 9, 11, 13};
            int result = JumpSearch.search(array, 7);

            assert result == 3 : "Expected index 3, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testMainPath_ElementAtMiddle",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testMainPath_ElementAtMiddle", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Element found at end of array
     */
    public TestResult testMainPath_ElementAtEnd() {
        long startTime = System.nanoTime();
        try {
            int[] array = {1, 3, 5, 7, 9, 11, 13};
            int result = JumpSearch.search(array, 13);

            assert result == 6 : "Expected index 6, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testMainPath_ElementAtEnd",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testMainPath_ElementAtEnd", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Element not found returns -1
     */
    public TestResult testMainPath_ElementNotFound() {
        long startTime = System.nanoTime();
        try {
            int[] array = {1, 3, 5, 7, 9, 11, 13};
            int result = JumpSearch.search(array, 6);

            assert result == -1 : "Expected -1, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testMainPath_ElementNotFound",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testMainPath_ElementNotFound", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Single element array - element found
     */
    public TestResult testMainPath_SingleElementFound() {
        long startTime = System.nanoTime();
        try {
            int[] array = {42};
            int result = JumpSearch.search(array, 42);

            assert result == 0 : "Expected index 0, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testMainPath_SingleElementFound",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testMainPath_SingleElementFound", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Single element array - element not found
     */
    public TestResult testMainPath_SingleElementNotFound() {
        long startTime = System.nanoTime();
        try {
            int[] array = {42};
            int result = JumpSearch.search(array, 99);

            assert result == -1 : "Expected -1, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testMainPath_SingleElementNotFound",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testMainPath_SingleElementNotFound", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Empty array
     */
    public TestResult testMainPath_EmptyArray() {
        long startTime = System.nanoTime();
        try {
            int[] array = {};
            int result = JumpSearch.search(array, 5);

            assert result == -1 : "Expected -1, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testMainPath_EmptyArray",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testMainPath_EmptyArray", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    // ============ CORNER CASES (Edge Cases) ============

    /**
     * Test: Duplicate elements
     */
    public TestResult testCornerCase_DuplicateElements() {
        long startTime = System.nanoTime();
        try {
            int[] array = {1, 2, 2, 2, 3, 4, 5};
            int result = JumpSearch.search(array, 2);

            // Should find one occurrence
            assert result >= 0 && result < array.length : "Expected valid index, got " + result;
            assert array[result] == 2 : "Expected element 2 at index " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testCornerCase_DuplicateElements",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testCornerCase_DuplicateElements", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: All elements identical
     */
    public TestResult testCornerCase_AllElementsIdentical() {
        long startTime = System.nanoTime();
        try {
            int[] array = {5, 5, 5, 5, 5};
            int result = JumpSearch.search(array, 5);

            assert result >= 0 && result < array.length : "Expected valid index, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testCornerCase_AllElementsIdentical",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testCornerCase_AllElementsIdentical", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Negative numbers
     */
    public TestResult testCornerCase_NegativeNumbers() {
        long startTime = System.nanoTime();
        try {
            int[] array = {-13, -11, -9, -7, -5, -3, -1};
            int result = JumpSearch.search(array, -7);

            assert result == 3 : "Expected index 3, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testCornerCase_NegativeNumbers",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testCornerCase_NegativeNumbers", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Mixed positive and negative numbers
     */
    public TestResult testCornerCase_MixedPositiveNegative() {
        long startTime = System.nanoTime();
        try {
            int[] array = {-5, -3, -1, 0, 2, 4, 6};
            int result = JumpSearch.search(array, 0);

            assert result == 3 : "Expected index 3, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testCornerCase_MixedPositiveNegative",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testCornerCase_MixedPositiveNegative", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Large numbers
     */
    public TestResult testCornerCase_LargeNumbers() {
        long startTime = System.nanoTime();
        try {
            int[] array = {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE};
            int result = JumpSearch.search(array, Integer.MAX_VALUE);

            assert result == 4 : "Expected index 4, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testCornerCase_LargeNumbers",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testCornerCase_LargeNumbers", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Null array handling
     */
    public TestResult testCornerCase_NullArray() {
        long startTime = System.nanoTime();
        try {
            JumpSearch.search(null, 5);
            return new TestResult("JumpSearch", "testCornerCase_NullArray", 0L,
                    "Expected IllegalArgumentException but no exception thrown");
        } catch (IllegalArgumentException e) {
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testCornerCase_NullArray",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testCornerCase_NullArray", 0L,
                    "Wrong exception type: " + e.getClass().getSimpleName());
        }
    }

    /**
     * Test: Array sorted verification
     */
    public TestResult testCornerCase_IsSortedValidation() {
        long startTime = System.nanoTime();
        try {
            int[] sortedArray = {1, 2, 3, 4, 5};
            int[] unsortedArray = {1, 3, 2, 4, 5};

            assert JumpSearch.isSorted(sortedArray) : "Expected sorted array to be detected as sorted";
            assert !JumpSearch.isSorted(unsortedArray) : "Expected unsorted array to be detected as unsorted";
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testCornerCase_IsSortedValidation",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testCornerCase_IsSortedValidation", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    // ============ PERFORMANCE TESTS ============

    /**
     * Test: Performance with 1,000 elements
     */
    public TestResult testPerformance_1KElements() {
        long startTime = System.nanoTime();
        try {
            int[] array = createSortedArray(1000);
            int target = array[500];
            int result = JumpSearch.search(array, target);

            assert result >= 0 : "Expected to find element";
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testPerformance_1KElements",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testPerformance_1KElements", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Performance with 10,000 elements
     */
    public TestResult testPerformance_10KElements() {
        long startTime = System.nanoTime();
        try {
            int[] array = createSortedArray(10_000);
            int target = array[9_999]; // Last element - worst case
            int result = JumpSearch.search(array, target);

            assert result >= 0 : "Expected to find element";
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testPerformance_10KElements",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testPerformance_10KElements", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Performance with 100,000 elements
     */
    public TestResult testPerformance_100KElements() {
        long startTime = System.nanoTime();
        try {
            int[] array = createSortedArray(100_000);
            int target = array[50_000]; // Middle element
            int result = JumpSearch.search(array, target);

            assert result >= 0 : "Expected to find element";
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testPerformance_100KElements",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testPerformance_100KElements", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Performance - element not found (worst case)
     */
    public TestResult testPerformance_ElementNotFoundWorstCase() {
        long startTime = System.nanoTime();
        try {
            int[] array = createSortedArray(50_000);
            int result = JumpSearch.search(array, -99999); // Smaller than all elements

            assert result == -1 : "Expected -1";
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testPerformance_ElementNotFoundWorstCase",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testPerformance_ElementNotFoundWorstCase", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Optimal jump size calculation
     */
    public TestResult testPerformance_JumpSizeCalculation() {
        long startTime = System.nanoTime();
        try {
            int size1K = 1000;
            int size10K = 10_000;
            int size100K = 100_000;

            int jumpSize1K = JumpSearch.calculateOptimalJumpSize(size1K);
            int jumpSize10K = JumpSearch.calculateOptimalJumpSize(size10K);
            int jumpSize100K = JumpSearch.calculateOptimalJumpSize(size100K);

            assert jumpSize1K == (int) Math.sqrt(1000) : "Jump size 1K incorrect";
            assert jumpSize10K == (int) Math.sqrt(10_000) : "Jump size 10K incorrect";
            assert jumpSize100K == (int) Math.sqrt(100_000) : "Jump size 100K incorrect";
            
            long endTime = System.nanoTime();
            return new TestResult("JumpSearch", "testPerformance_JumpSizeCalculation",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("JumpSearch", "testPerformance_JumpSizeCalculation", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    // ============ HELPER METHODS ============

    /**
     * Creates a sorted array of integers from 0 to size-1
     */
    private int[] createSortedArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = i;
        }
        return array;
    }
}
