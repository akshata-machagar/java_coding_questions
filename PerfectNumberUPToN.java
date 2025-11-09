package Number_Logic_And_Math;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PerfectNumberUPToN {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter upper limit (N): ");
        int n = Integer.parseInt(br.readLine());

        System.out.println("Perfect numbers up to " +n+ " : ");

        for(int i = 1; i<= n ; i++ )
        {
            int sum = 0;
            for(int j =1 ; j <= i/2 ; j++)
            {
                if(i % j == 0)
                sum = sum + j;
            }

            if(sum == i)
             System.out.print(i + " ");
        }



    }
}
