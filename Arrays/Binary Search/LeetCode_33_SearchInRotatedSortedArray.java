
 /*
  * LeetCode 33 - Search in Rotated Sorted Array
  *
  * Difficulty: Medium
  * Topics: Array, Binary Search
  *
  * Problem:
  * Given a sorted array that has been rotated at an unknown
  * pivot, find the index of the target element.
  *
  * If the target is not found, return -1.
  *
  * Approach:
  * Use Modified Binary Search.
  * At least one half of the current search range will always
  * be sorted. Identify the sorted half and check whether
  * the target lies within that range.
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

            // Calculate the middle index
            int mid = start + (end - start) / 2;

            // If the target is found, return its index
            if (nums[mid] == target) {
                return mid;
            }

            // Check if the left half is sorted
            else if (nums[start] <= nums[mid]) {

                // Check if the target lies within the sorted left half
                if (target >= nums[start] && target < nums[mid]) {

                    // Search in the left half
                    end = mid - 1;
                }
                else {

                    // Target is not in the sorted left half,
                    // so search in the right half
                    start = mid + 1;
                }
            }

            // Otherwise, the right half must be sorted
            else {

                // Check if the target lies within the sorted right half
                if (target <= nums[end] && target > nums[mid]) {

                    // Search in the right half
                    start = mid + 1;
                }
                else {

                    // Target is not in the sorted right half,
                    // so search in the left half
                    end = mid - 1;
                }
            }
        }

        // Return -1 if the target is not found
        return -1;
    }
}
