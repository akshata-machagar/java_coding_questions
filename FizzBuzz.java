package control_structures;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class FizzBuzz {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter Number of elements : ");
        int n = Integer.parseInt(br.readLine());

        for(int i = 1; i <= n; i++)
        {
            if(i % 3 == 0 && i % 5 == 0)
            {
                System.out.println("FizzBuzz");
            }else if(i % 3 == 0)
            {
                System.out.println("Fizz");

            }else if(i % 5 == 0)
            {
                System.out.println("Buzz");

            }else{
                System.out.println(i);

            }
        }

    }
}
