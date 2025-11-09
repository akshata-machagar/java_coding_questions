package Logical_Thinking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SpiralMatrix {
     public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter n: ");
        int n = Integer.parseInt(br.readLine());

        int matrix[][] = new int[n][n];
        int num = 1;
        int top = 0;
        int bottom = n-1;
        int left = 0;
        int right = n-1;

        while(num <= n*n)
        {
            for(int i = left ; i <= right; i++)
            {
                matrix[top][i] = num++;
            }
            top++;

            for(int i = top; i <= bottom; i++)
            {
                matrix[i][right] = num++;
            }
            right --;
            
            for(int i = right ; i >= left ; i--)
            {
                matrix[bottom][i] = num++;
            }
            bottom --;


            for(int i = bottom; i >= top; i--)
            {
                matrix[i][left] = num++;
            }
            left ++;
        }


        System.out.println("Spiral Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
 }
}
