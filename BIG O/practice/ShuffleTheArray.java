// Question: Given an array 'nums' consisting of 2n elements in the form [x1,x2,...,xn,y1,y2,...,yn],
// return the array in the form [x1,y1,x2,y2,...,xn,yn].
// Example: Input: nums = [2,5,1,3,4,7], n = 3
// Output: [2,3,5,4,1,7]
// Explanation: Since x1=2, x2=5, x3=1, y1=3, y2=4, y3=7, so [2,3,5,4,1,7]

// Logic:
// - The array has 2n elements: first n are x's, next n are y's.
// - Create a new array of size 2n.
// - Use two pointers: one for x's (i from 0 to n-1), one for y's (j from n to 2n-1).
// - For each position in result, place x then y alternately.
// - Time Complexity: O(n), as we iterate through the array once.
// - Space Complexity: O(n), for the new array.

public class ShuffleTheArray {

    public static int[] shuffle(int[] nums, int n) {
        int[] result = new int[2 * n];  // New array to store shuffled elements
        int xIndex = 0;  // Pointer for x elements (0 to n-1)
        int yIndex = n;  // Pointer for y elements (n to 2n-1)

        for (int i = 0; i < n; i++) {  // Loop n times
            result[2 * i] = nums[xIndex];      // Place x at even positions (0,2,4,...)
            result[2 * i + 1] = nums[yIndex];  // Place y at odd positions (1,3,5,...)
            xIndex++;  // Move to next x
            yIndex++;  // Move to next y
        }

        return result;  // Return the shuffled array
    }

    public static void main(String[] args) {
        int[] nums = {2, 5, 1, 3, 4, 7};
        int n = 3;
        int[] shuffled = shuffle(nums, n);
        System.out.print("Shuffled array: ");
        for (int num : shuffled) {
            System.out.print(num + " ");
        }
        // Output: Shuffled array: 2 3 5 4 1 7
    }
}