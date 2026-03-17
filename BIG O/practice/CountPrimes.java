// Question: Count the number of prime numbers less than a non-negative number n.
// A prime number is a natural number greater than 1 that has no positive divisors other than 1 and itself.
// Example: Input: n = 10, Output: 4 (primes: 2,3,5,7)

// Logic:
// - Use Sieve of Eratosthenes: Create a boolean array isPrime[] where isPrime[i] represents if i is prime.
// - Initially, assume all numbers from 2 to n-1 are prime.
// - For each prime i, mark all multiples of i as not prime (starting from i*i to avoid duplicates).
// - Count the number of true values in isPrime[].
// - Time Complexity: O(n log log n), Space Complexity: O(n)

public class CountPrimes {  // Fixed: Class name should start with uppercase

    public static int countPrimes(int n) {
        if (n <= 2) return 0;  // No primes less than 2

        boolean[] isPrime = new boolean[n];  // Array to mark primes
        for (int i = 2; i < n; i++) {
            isPrime[i] = true;  // Assume all are prime initially
        }

        for (int i = 2; i * i < n; i++) {  // Loop up to sqrt(n)
            if (isPrime[i]) {  // If i is prime
                for (int j = i * i; j < n; j += i) {  // Mark multiples of i as not prime
                    isPrime[j] = false;
                }
            }
        }

        int count = 0;
        for (int i = 2; i < n; i++) {
            if (isPrime[i]) count++;  // Count primes
        }
        return count;
    }

    public static void main(String[] args) {
        int n = 20;
        System.out.println("Number of primes less than " + n + ": " + countPrimes(n));  // Output: 8 (2,3,5,7,11,13,17,19)
    }
}
