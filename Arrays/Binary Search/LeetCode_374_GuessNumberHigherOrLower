
 /*
  * LeetCode 374 - Guess Number Higher or Lower
  *
  * Difficulty: Easy
  * Topics: Binary Search
  *
  * Problem:
  * We are given a number n, and a picked number between 1 and n.
  * Use the guess API to identify the picked number.
  *
  * The guess API returns:
  * -1 : Our guess is higher than the picked number.
  *  1 : Our guess is lower than the picked number.
  *  0 : Our guess is equal to the picked number.
  *
  * Approach:
  * Use Binary Search to narrow down the possible range
  * based on the result returned by the guess API.
  *
  * Time Complexity: O(log n)
  * Space Complexity: O(1)
  */

public class Solution extends GuessGame {
    public int guessNumber(int n) {

        // Initialize the search range from 1 to n
        int start = 1;
        int end = n;

        // Continue searching while the search range is valid
        while (start <= end) {

            // Calculate the middle number of the current range
            int mid = start + (end - start) / 2;

            // Get the result from the guess API
            int result = guess(mid);

            // If the guessed number is correct, return it
            if (result == 0) {
                return mid;
            }

            // If our guess is lower than the picked number,
            // search in the right half
            else if (result == 1) {
                start = mid + 1;
            }

            // If our guess is higher than the picked number,
            // search in the left half
            else {
                end = mid - 1;
            }
        }

        // Return -1 if the picked number is not found
        return -1;
    }
}
