package tests;

import algorithms.BinarySearch;

/**
 * Comprehensive test suite for Binary Search algorithm.
 * Tests main execution paths, corner cases, and performance.
 */
public class BinarySearchTest {

    // ============ MAIN EXECUTION PATHS (Happy Paths) ============

    /**
     * Test: Element found at start of array
     */
    public TestResult testMainPath_ElementAtStart() {
        long startTime = System.nanoTime();
        try {
            int[] array = {1, 3, 5, 7, 9, 11, 13};
            int result = BinarySearch.search(array, 1);

            assert result == 0 : "Expected index 0, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testMainPath_ElementAtStart",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testMainPath_ElementAtStart", 0L,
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
            int result = BinarySearch.search(array, 7);

            assert result == 3 : "Expected index 3, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testMainPath_ElementAtMiddle",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testMainPath_ElementAtMiddle", 0L,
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
            int result = BinarySearch.search(array, 13);

            assert result == 6 : "Expected index 6, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testMainPath_ElementAtEnd",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testMainPath_ElementAtEnd", 0L,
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
            int result = BinarySearch.search(array, 6);

            assert result == -1 : "Expected -1, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testMainPath_ElementNotFound",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testMainPath_ElementNotFound", 0L,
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
            int result = BinarySearch.search(array, 42);

            assert result == 0 : "Expected index 0, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testMainPath_SingleElementFound",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testMainPath_SingleElementFound", 0L,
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
            int result = BinarySearch.search(array, 99);

            assert result == -1 : "Expected -1, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testMainPath_SingleElementNotFound",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testMainPath_SingleElementNotFound", 0L,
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
            int result = BinarySearch.search(array, 5);

            assert result == -1 : "Expected -1, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testMainPath_EmptyArray",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testMainPath_EmptyArray", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    // ============ CORNER CASES (Edge Cases) ============

    /**
     * Test: Duplicate elements - basic search
     */
    public TestResult testCornerCase_DuplicateElements() {
        long startTime = System.nanoTime();
        try {
            int[] array = {1, 2, 2, 2, 3, 4, 5};
            int result = BinarySearch.search(array, 2);

            // Should find one occurrence (not necessarily the leftmost)
            assert result >= 0 && result < array.length : "Expected valid index, got " + result;
            assert array[result] == 2 : "Expected element 2 at index " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testCornerCase_DuplicateElements",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testCornerCase_DuplicateElements", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Duplicate elements - find leftmost
     */
    public TestResult testCornerCase_DuplicateElementsLeftmost() {
        long startTime = System.nanoTime();
        try {
            int[] array = {1, 2, 2, 2, 3, 4, 5};
            int result = BinarySearch.searchLeftmost(array, 2);

            assert result == 1 : "Expected leftmost index 1, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testCornerCase_DuplicateElementsLeftmost",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testCornerCase_DuplicateElementsLeftmost", 0L,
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
            int result = BinarySearch.search(array, 5);

            assert result >= 0 && result < array.length : "Expected valid index, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testCornerCase_AllElementsIdentical",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testCornerCase_AllElementsIdentical", 0L,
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
            int result = BinarySearch.search(array, -7);

            assert result == 3 : "Expected index 3, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testCornerCase_NegativeNumbers",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testCornerCase_NegativeNumbers", 0L,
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
            int result = BinarySearch.search(array, 0);

            assert result == 3 : "Expected index 3, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testCornerCase_MixedPositiveNegative",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testCornerCase_MixedPositiveNegative", 0L,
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
            int result = BinarySearch.search(array, Integer.MAX_VALUE);

            assert result == 4 : "Expected index 4, got " + result;
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testCornerCase_LargeNumbers",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testCornerCase_LargeNumbers", 0L,
                    e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Test: Null array handling
     */
    public TestResult testCornerCase_NullArray() {
        long startTime = System.nanoTime();
        try {
            BinarySearch.search(null, 5);
            return new TestResult("BinarySearch", "testCornerCase_NullArray", 0L,
                    "Expected IllegalArgumentException but no exception thrown");
        } catch (IllegalArgumentException e) {
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testCornerCase_NullArray",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testCornerCase_NullArray", 0L,
                    "Wrong exception type: " + e.getClass().getSimpleName());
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
            int result = BinarySearch.search(array, target);

            assert result >= 0 : "Expected to find element";
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testPerformance_1KElements",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testPerformance_1KElements", 0L,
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
            int result = BinarySearch.search(array, target);

            assert result >= 0 : "Expected to find element";
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testPerformance_10KElements",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testPerformance_10KElements", 0L,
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
            int result = BinarySearch.search(array, target);

            assert result >= 0 : "Expected to find element";
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testPerformance_100KElements",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testPerformance_100KElements", 0L,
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
            int result = BinarySearch.search(array, -99999); // Smaller than all elements

            assert result == -1 : "Expected -1";
            
            long endTime = System.nanoTime();
            return new TestResult("BinarySearch", "testPerformance_ElementNotFoundWorstCase",
                    (endTime - startTime));
        } catch (Exception e) {
            return new TestResult("BinarySearch", "testPerformance_ElementNotFoundWorstCase", 0L,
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
