
 /*
  * LeetCode 153 - Find Minimum in Rotated Sorted Array
  *
  * Difficulty: Medium
  * Topics: Array, Binary Search
  *
  * Problem:
  * Given a sorted array that has been rotated between 1 and n times,
  * find and return the minimum element.
  *
  * All elements in the array are unique.
  *
  * Approach:
  * Use Modified Binary Search to find the minimum element.
  * Compare the middle element with the last element to identify
  * which portion of the array contains the minimum.
  *
  * Time Complexity: O(log n)
  * Space Complexity: O(1)
  */

class Solution {
    public int findMin(int[] nums) {

        // Initialize pointers to the first and last indices
        int start = 0;
        int end = nums.length - 1;

        // Initially consider the last element as the minimum
        int min = nums[end];

        // Continue searching while the search range is valid
        while (start <= end) {

            // Calculate the middle index
            int mid = start + (end - start) / 2;

            // Update minimum if the middle element is smaller
            if (nums[mid] < min) {
                min = nums[mid];
            }

            // If the middle element is greater than the last element,
            // the minimum must be in the right half
            else if (nums[mid] > nums[end]) {
                start = mid + 1;
            }

            // Otherwise, the minimum is in the left half,
            // including the middle element
            else {
                end = mid - 1;
            }
        }

        // Return the minimum element
        return min;
    }
}
