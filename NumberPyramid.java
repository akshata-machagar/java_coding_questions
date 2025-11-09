package Logical_Thinking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class NumberPyramid {
     public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter number of rows: ");
        int n = Integer.parseInt(br.readLine());    
         int num = 1;

        for (int i = 1; i <= n; i++) {
            // Print leading spaces to center the pyramid
            for (int space = n - i; space > 0; space--) {
                System.out.print(" "); // two spaces for proper alignment
            }

            // Print numbers for each row
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " " );
                num++;
            }
            System.out.println();
         }

     }   
}
