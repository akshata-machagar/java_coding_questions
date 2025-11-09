package Number_Logic_And_Math;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SumOfPrimesSimple {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter starting number: ");
        int start = Integer.parseInt(br.readLine());

        System.out.print("Enter ending number: ");
        int end = Integer.parseInt(br.readLine());

        int sum = 0;

        System.out.println("Prime numbers between " + start + " and " + end + " are:");

        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
                sum += i;
            }
        }

        System.out.println("\nSum of all prime numbers = " + sum);
    }

    // Function to check if a number is prime
    static boolean isPrime(int n) {
        if (n <= 1)
            return false;  // numbers <= 1 are not prime

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return false; // divisible by other number → not prime
        }
        return true; // otherwise prime
    }
}
