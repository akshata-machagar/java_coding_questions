package Logical_Thinking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class MagicSquareValidator {
        public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter size of matrix (n): ");
        int n = Integer.parseInt(br.readLine());
        
        int matrix[][] = new int[n][n];
        System.out.println("Enter matrix elements (each row on a new line, space-separated):");

        for(int i = 0; i<n ; i++)
        {
            String[] row = br.readLine().trim().split("\\s+"); // split row by spaces
            for(int j = 0; j < n ; j++)
            {
                matrix[i][j] = Integer.parseInt(row[j]);
            }
        }


        int sumDiag1 = 0, sumDiag2 = 0;
        for(int i = 0; i < n ; i++)
        {
            sumDiag1 = sumDiag1 + matrix[i][i];
            sumDiag2 = sumDiag2 + matrix[i][n - 1 - i];
        }

        if(sumDiag1 != sumDiag2)
        {
            System.out.println("Not a magic square");
            return;
        }

        int targetSum = sumDiag1;

        for(int i =0; i<n; i++)
        {
            int rowSum = 0, colSum = 0;

            for(int j =0 ; j < n ; j++)
            {
                rowSum = rowSum + matrix[i][j];
                colSum =colSum + matrix[j][i];
            }

            if(rowSum != targetSum || colSum != targetSum)
            {
                System.out.println("Not a magic square");
                return ;
            }
        }
        System.out.println("Magic Square!");

 }
}