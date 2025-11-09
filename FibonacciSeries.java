package Number_Logic_And_Math;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class FibonacciSeries {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter number of terms: ");
        int n = Integer.parseInt(br.readLine());

        int a= 0, b=1;
        System.out.println("Fibonacci Series : ");

        for(int i =1; i <= n ; i++)
        {
            System.err.print(a + " ");
            int next = a+b;
            a=b;
            b=next;
        }

    }
}
