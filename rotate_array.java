package Arrays;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class rotate_array {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter number of elements: ");
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }


        System.err.println("Enter Value of k (positions to rotate) : ");
        int k = Integer.parseInt(br.readLine());
        k = k % n;


        int[] rotated = new int[n];
        for (int i =0; i<n ; i++)
        {
            rotated[(i + k) % n] = arr[i];
        }

         System.out.print("Array after rotation: ");
        for (int num : rotated) {
            System.out.print(num + " ");
        }
    }
}
