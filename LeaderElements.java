package Logical_Thinking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class LeaderElements {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter number of elements: ");
        int n = Integer.parseInt(br.readLine());
        int arr[] = new int[n];

        System.out.println("Enter " +n+ " elements : ");
        String parts[] = br.readLine().split(" ");

        for(int i = 0; i < n; i++)
        {
            arr[i] = Integer.parseInt(parts[i]);
        }

        System.out.print("Leader elements: ");
        int maxFromRight = arr[n-1];
        System.out.print(maxFromRight + " "); // last element is always a leader

        for(int i = n-2 ; i >= 0 ; i--)
        {
            if(arr[i] > maxFromRight)
            {
                System.out.println(arr[i] + " ");
                maxFromRight = arr[i];
            }
        }
    }
}
