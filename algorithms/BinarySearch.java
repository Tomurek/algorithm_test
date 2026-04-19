package algorithms;

/**
 * Binary Search Algorithm - O(log n)
 * Searches for a target element in a sorted array using divide-and-conquer approach.
 */
public class BinarySearch {

    /**
     * Searches for target element in sorted array using binary search (iterative).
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

        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2; // Prevent integer overflow
            int midValue = array[mid];

            if (midValue == target) {
                return mid; // Found
            } else if (midValue < target) {
                left = mid + 1; // Search right half
            } else {
                right = mid - 1; // Search left half
            }
        }

        return -1; // Not found
    }

    /**
     * Searches for target and returns leftmost index if target appears multiple times.
     * 
     * @param array sorted integer array
     * @param target value to search for
     * @return leftmost index of target if found, -1 otherwise
     * @throws IllegalArgumentException if array is null
     */
    public static int searchLeftmost(int[] array, int target) {
        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        int left = 0;
        int right = array.length - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midValue = array[mid];

            if (midValue == target) {
                result = mid; // Mark found position
                right = mid - 1; // Continue searching in left half
            } else if (midValue < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }
}
