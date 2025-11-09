package control_structures;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SumOfDigits {

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter a number : ");
        int num = Integer.parseInt(br.readLine());

        while ( num >= 10 )
        {
            int sum = 0;
            while (num > 0)
            {
                sum = sum + (num % 10);
                num = num /10;
            }

            num = sum;
        }
        
        System.out.println("Single Digit result: " + num);
    }
}
