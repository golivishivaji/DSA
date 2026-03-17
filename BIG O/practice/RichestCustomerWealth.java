// Question: You are given a 2D array 'accounts' where accounts[i][j] is the amount of money the i-th customer has in the j-th bank.
// Return the wealth that the richest customer has. A customer's wealth is the amount of money they have in all their bank accounts.
// The richest customer is the one with the maximum wealth.

// Logic:
// - Iterate through each customer (each subarray in accounts).
// - For each customer, calculate the sum of their bank accounts.
// - Keep track of the maximum sum found so far.
// - Return the maximum sum.

// Time Complexity: O(m * n), where m is number of customers, n is average number of banks per customer.
// Space Complexity: O(1), as we only use a few variables.

public class RichestCustomerWealth {  // Fixed: Class name should start with uppercase

    public static int maximumWealth(int[][] accounts) {
        int maxWealth = 0;  // Initialize maxWealth to 0
        for (int[] customer : accounts) {  // Loop through each customer
            int sum = 0;  // Sum for current customer
            for (int bank : customer) {  // Loop through each bank account of the customer
                sum += bank;  // Add the amount to sum
            }
            if (sum > maxWealth) {  // If this customer's sum is greater than current max
                maxWealth = sum;  // Update maxWealth
            }
        }
        return maxWealth;  // Return the maximum wealth found
    }

    public static void main(String[] args) {
        int[][] accounts = {
            {1, 2, 3},  // Customer 1: wealth = 1+2+3=6
            {3, 2, 1},  // Customer 2: wealth = 3+2+1=6
            {4, 5, 6}   // Customer 3: wealth = 4+5+6=15
        };
        System.out.println("Richest customer's wealth: " + maximumWealth(accounts));  // Output: 15
    }
}
