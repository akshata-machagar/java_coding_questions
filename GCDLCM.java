package control_structures;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class GCDLCM {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter first number: ");
        int a = Integer.parseInt(br.readLine());
        System.out.print("Enter second number: ");
        int b = Integer.parseInt(br.readLine());

        int gcd = 1;
        for(int i =1 ; i <= a && i <= b; i++)
        {
            if(a % i == 0 && b % i == 0)
            {
                gcd = i;
            }
        }  

        int lcm = (a * b) / gcd;

        System.out.println("GCD = " + gcd);
        System.out.println("LCM = " + lcm);
    }

}
