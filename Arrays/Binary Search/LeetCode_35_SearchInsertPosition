
 /*
  * LeetCode 35 - Search Insert Position
  *
  * Difficulty: Easy
  * Topics: Array, Binary Search
  *
  * Problem:
  * Given a sorted array of distinct integers and a target value,
  * return the index if the target is found.
  * Otherwise, return the index where it would be inserted
  * in order to maintain the sorted order.
  *
  * Approach:
  * Use Binary Search to find the target.
  * If the target is not found, the start pointer
  * indicates the correct insertion position.
  *
  * Time Complexity: O(log n)
  * Space Complexity: O(1)
  */

class Solution {
    public int searchInsert(int[] nums, int target) {

        // Initialize pointers to the first and last indices
        int start = 0;
        int end = nums.length - 1;

        // Continue searching while the search range is valid
        while (start <= end) {

            // Calculate the middle index of the current search range
            int mid = start + (end - start) / 2;

            // If the target is found, return its index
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

        // If target is not found, start represents its correct insertion position
        return start;
    }
}
