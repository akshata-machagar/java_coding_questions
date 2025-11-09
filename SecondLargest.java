package Arrays;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class SecondLargest {
     public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter size of array: ");
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int [n];
     
        System.out.println("Enter " + n + " Elements : ");
        for(int i=0; i< n; i++)
        {
            arr[i]=Integer.parseInt(br.readLine());
            
        }


        int largest = Integer.MIN_VALUE;
        int SecondLargest = Integer.MIN_VALUE;

        System.out.println("Largest number :" + largest);
        System.out.println("Second Largest number :" + SecondLargest);

        for(int num : arr)
        {
            if(num > largest){
            SecondLargest = largest;
            largest = num;

        }else if(num > SecondLargest && num != largest)
        {
            SecondLargest = num;
        }

     }

             System.out.println("Second Largest Element : " + SecondLargest);

    }
}
