package Logical_Thinking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PascalsTriangle {
     public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter number of rows: ");
        int n = Integer.parseInt(br.readLine());

       for(int i = 0; i < n ; i++)
       {
         for(int j = 0; j < n-i ; j++)
        {
            System.out.print(" ");
        }

        int number = 1;
        for(int j = 0; j <= i ; j++)
        {
            System.out.print(number + " ");
            number = number * (i - j) / (j + 1);
        }

        System.out.println();
       }
    }
}
