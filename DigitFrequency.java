package Logical_Thinking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class DigitFrequency {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter a number: ");
        String number = br.readLine();

        int freq[] = new int[10]; //digits 0-9

        for(char c: number.toCharArray())
        {
            if(Character.isDigit(c))
            {
                freq[c - '0'] ++ ;
            }
        }

        System.out.println("Digit Frequencies : ");
        for (int i = 0; i < 10; i++) {
            if(freq[i] > 0)
            {
                System.out.println("Digit " + i + " : " + freq[i] + " times");
            }
            
        }

    } 
}
