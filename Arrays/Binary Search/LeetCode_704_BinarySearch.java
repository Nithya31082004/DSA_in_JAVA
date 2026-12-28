
/*
 * LeetCode 704 - Binary Search
 *
 * Difficulty: Easy
 * Topics: Array, Binary Search
 *
 * Problem:
 * Given a sorted array and a target element, return the index
 * of the target if it exists. Otherwise, return -1.
 *
 * Approach:
 * Use Binary Search to repeatedly divide the search range
 * into two halves until the target is found.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

class Solution {
    public int search(int[] nums, int target) {

        // Initialize pointers to the first and last indices
        int start = 0;
        int end = nums.length - 1;

        // Continue searching while the search range is valid
        while (start <= end) {

            // Calculate the middle index of the current search range
            int mid = start + (end - start) / 2;

            // If the middle element matches the target, return its index
            if (target == nums[mid]) {
                return mid;
            }

            // If target is greater, search in the right half
            else if (target > nums[mid]) {
                start = mid + 1;
            }

            // If target is smaller, search in the left half
            else {
                end = mid - 1;
            }
        }

        // Return -1 if the target is not present in the array
        return -1;
    }
}
