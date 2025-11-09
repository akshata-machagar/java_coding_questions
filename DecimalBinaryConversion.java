package Number_Logic_And_Math;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class DecimalBinaryConversion {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Choose conversion:");
        System.out.println("1. Decimal to Binary");
        System.out.println("2. Binary to Decimal");
        System.out.print("Enter your choice: ");
        int choice = Integer.parseInt(br.readLine());

        if(choice == 1)
        {
              // Decimal → Binary
            System.out.print("Enter a decimal number: ");
            int decimal = Integer.parseInt(br.readLine());
            String binary = "";

            while(decimal > 0)
            {
                int remainder = decimal % 2;
                binary = remainder + binary;
                decimal = decimal/2;
            }

            System.out.println("Binary number: " + binary);
        }else if(choice == 2)
        {
            // Binary → Decimal
             System.out.print("Enter a binary number: ");
            String binary = br.readLine();
            int decimal = 0;

            for (int i = 0; i < binary.length(); i++) {
                char bit = binary.charAt(binary.length() - 1 - i);
                if (bit == '1') {
                    decimal += Math.pow(2, i);
                }
            }

            System.out.println("Decimal number: " + decimal);
        } 
        else {
            System.out.println("Invalid choice!");
        }
        }




    }

