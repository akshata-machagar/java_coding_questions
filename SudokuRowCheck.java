package Logical_Thinking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;

public class SudokuRowCheck {
  public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter 9 numbers for the Sudoku row (1–9):");
        String input[] = br.readLine().split("\\s+");

        if(input.length != 9)
        {
            System.out.println("Invalid input! Please enter exactly 9 numbers.");
            return;
        }

        HashSet<Integer> digits =  new HashSet<>();
        boolean valid = true;

        for(String s : input)
        {
            int num = Integer.parseInt(s);
            if(num < 1 || num > 9 || !digits.add(num))
            {
                valid = false;
                break;
            }
        }

        if(valid)
        {
            System.err.println("Row is valid");
        }else{
            System.out.println("Row is invalid");
        }
        
  }
}
