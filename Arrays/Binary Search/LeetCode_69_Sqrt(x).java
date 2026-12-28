
 /*
  * LeetCode 69 - Sqrt(x)
  *
  * Difficulty: Easy
  * Topics: Math, Binary Search
  *
  * Problem:
  * Given a non-negative integer x, return the square root of x
  * rounded down to the nearest integer.
  *
  * Do not use built-in exponent functions or operators.
  *
  * Approach:
  * Use Binary Search to find the integer whose square is equal
  * to or closest to x without exceeding it.
  *
  * Time Complexity: O(log x)
  * Space Complexity: O(1)
  */

class Solution {
    public int mySqrt(int x) {

        // Initialize the search range from 0 to x
        int start = 0;
        int end = x;

        // Continue searching while the search range is valid
        while (start <= end) {

            // Calculate the middle number of the current range
            int mid = start + (end - start) / 2;

            // Use long to prevent integer overflow during multiplication
            long sq = (long) mid * mid;

            // If the square equals x, return mid
            if (sq == x) {
                return mid;
            }

            // If the square is greater than x,
            // search in the left half
            else if (sq > x) {
                end = mid - 1;
            }

            // If the square is smaller than x,
            // search in the right half
            else {
                start = mid + 1;
            }
        }

        // Return end, which represents the integer square root
        // rounded down to the nearest integer
        return end;
    }
}
