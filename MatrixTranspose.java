package Logical_Thinking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class MatrixTranspose {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter number of rows: ");
        int rows = Integer.parseInt(br.readLine());
        System.out.print("Enter number of columns: ");
        int cols = Integer.parseInt(br.readLine());

        int matrix[][] = new int[rows][cols];
        System.out.println("Enter matrix elements : ");
        

        for(int i = 0 ; i < rows; i++)
        {
            for(int j = 0 ; j < cols; j++)
            {
                matrix[i][j] = Integer.parseInt(br.readLine());
            }
        }

        System.out.println("Original matrix : ");
        for(int i = 0 ; i < rows; i++)
        {
            for(int j = 0 ; j < cols ; j++)
            {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();

        }

        System.out.println("Transpose of matrix : ");
        for(int i = 0 ; i < cols; i++)
        {
            for(int j = 0 ; j < rows; j++)
            {
                System.out.print(matrix[j][i] + " ");
            }
            System.out.println();

        }

    }
}
