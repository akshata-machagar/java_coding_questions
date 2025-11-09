package Arrays;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MissingNumber {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter n (maximum number in sequence): ");
        int n = Integer.parseInt(br.readLine());

        int[] arr = new int[n-1];

        System.out.println("Enter " + (n - 1) + " numbers (from 1 to " + n + "):");
        int arrsum = 0;

        String parts[] = br.readLine().split(" ");

        for(int i =0; i< n-1; i++)
        {
            arr[i] = Integer.parseInt(parts[i]);
            arrsum = arrsum + arr[i];
        }

        int totalSum = n * (n + 1) /2;
        int missing = totalSum - arrsum ;

        System.err.println("Missing number is : " + missing);
    }
}
