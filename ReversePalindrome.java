package control_structures;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ReversePalindrome {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));

        System.out.println("Enter a Number : ");
        int num = Integer.parseInt(br.readLine());
        int og = num;
        int reversed = 0;

        while ( num > 0)
        {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num = num / 10;
        }

        System.out.println("Reversed number :  " + reversed);

        if(og == reversed)
        {
            System.out.println("It is palindrome");
        }else{
            System.out.println("It is not palindrome");
        }

    }
}
