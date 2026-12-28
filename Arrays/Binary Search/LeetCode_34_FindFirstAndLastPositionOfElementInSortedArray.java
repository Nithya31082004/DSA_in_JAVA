
 /*
  * LeetCode 34 - Find First and Last Position of Element in Sorted Array
  *
  * Difficulty: Medium
  * Topics: Array, Binary Search
  *
  * Problem:
  * Given a sorted array of integers and a target value,
  * find the first and last positions of the target.
  *
  * If the target is not found, return [-1, -1].
  *
  * Approach:
  * Use Binary Search twice:
  * 1. Find the first occurrence of the target.
  * 2. Find the last occurrence of the target.
  *
  * Time Complexity: O(log n)
  * Space Complexity: O(1)
  */

class Solution {
    public int[] searchRange(int[] nums, int target) {

        // Initialize the search range and occurrence indices
        int start = 0;
        int end = nums.length - 1;
        int first = -1;
        int last = -1;

        // First Binary Search: Find the first occurrence
        while (start <= end) {

            // Calculate the middle index
            int mid = start + (end - start) / 2;

            // If the target is found, store its index
            if (target == nums[mid]) {
                first = mid;

                // Continue searching in the left half
                // to find an earlier occurrence
                end = mid - 1;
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

        // Reset the search range for the second Binary Search
        start = 0;
        end = nums.length - 1;

        // Second Binary Search: Find the last occurrence
        while (start <= end) {

            // Calculate the middle index
            int mid = start + (end - start) / 2;

            // If the target is found, store its index
            if (target == nums[mid]) {
                last = mid;

                // Continue searching in the right half
                // to find a later occurrence
                start = mid + 1;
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

        // Return the first and last occurrence indices
        return new int[] {first, last};
    }
}
