package algorithms;

/**
 * Jump Search Algorithm - O(√n)
 * Searches for a target element in a sorted array by jumping ahead by fixed steps.
 * Optimal step size: k = √n
 */
public class JumpSearch {

    /**
     * Searches for target element in sorted array using jump search.
     * Jump size is calculated as k = √n (square root of array length).
     * 
     * @param array sorted integer array
     * @param target value to search for
     * @return index of target if found, -1 otherwise
     * @throws IllegalArgumentException if array is null
     */
    public static int search(int[] array, int target) {
        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        int n = array.length;
        if (n == 0) {
            return -1;
        }

        // Calculate optimal jump size: k = √n
        int k = (int) Math.sqrt(n);

        // Find block where target may be present
        int prev = 0;
        while (array[Math.min(k, n) - 1] < target) {
            prev = k;
            k += (int) Math.sqrt(n);
            if (prev >= n) {
                return -1; // Target is larger than all elements
            }
        }

        // Linear search in identified block
        while (array[prev] < target) {
            prev++;
            if (prev == Math.min(k, n)) {
                return -1; // Target not found in this block
            }
        }

        // Check if target is found
        if (array[prev] == target) {
            return prev;
        }

        return -1; // Not found
    }

    /**
     * Validates if array is sorted (for testing purposes).
     * 
     * @param array array to validate
     * @return true if sorted in ascending order, false otherwise
     */
    public static boolean isSorted(int[] array) {
        if (array == null || array.length <= 1) {
            return true;
        }

        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[i - 1]) {
                return false;
            }
        }

        return true;
    }

    /**
     * Returns the optimal jump size for array of given length.
     * 
     * @param arrayLength length of the array
     * @return optimal jump size k = √n
     */
    public static int calculateOptimalJumpSize(int arrayLength) {
        return (int) Math.sqrt(arrayLength);
    }
}
