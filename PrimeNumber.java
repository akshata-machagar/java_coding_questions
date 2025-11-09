package control_structures;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PrimeNumber {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter a number : ");
        int no = Integer.parseInt(br.readLine());
        boolean isPrime =  true;

        if(no <= 1)
        {
            isPrime = false;
        }else{
            for(int i = 2; i <= no/2 ; i++ )
            {
                if(no % i == 0)
                {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime)
        System.out.println(no +" is prime Number");
        else{
            System.out.println(no + " is not prime ");
            System.out.println("Factors : ");
            for(int i= 1 ; i<=no; i++)
            {

                if(no % i == 0)
                {
                    System.out.println(i+ " ");

                }
            }

        }


    }
}
