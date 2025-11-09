package Arrays;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class CheckSorted  {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter number of elements: ");
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];
         
        System.out.println("Enter " + n + " elements:");

        String parts[] = br.readLine().split(" ") ;
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(parts[i]);
        }

        boolean ascending = true, descending = true;

        for (int i = 1 ; i< n; i++)
        {
            if(arr[i] < arr[i -1]) ascending = false;
            if(arr[i] > arr[i-1]) descending = false;
        }



        if(ascending)
        {
            System.err.println("Array is sorted in ascending order");
        }else if(descending)
        {
            System.err.println("Array is sorted in descending order " );

        }else
        System.err.println("Array is unsorted");

        
}
}
