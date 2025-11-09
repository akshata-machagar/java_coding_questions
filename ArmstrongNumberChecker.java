package Number_Logic_And_Math;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ArmstrongNumberChecker {
     public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter a number: ");
        int num = Integer.parseInt(br.readLine());

        int temp = num;
        int sum = 0;

        while(temp > 0)
        {
            int digit = temp % 10;
            sum = sum + (digit * digit * digit);
            temp = temp/10;
        }

        if(sum == num)
        System.out.println(num + " is an Armstrong number.");
        else
            System.out.println(num + " is NOT an Armstrong number.");

     }
}
