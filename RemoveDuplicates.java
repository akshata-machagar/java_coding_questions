package Arrays;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.LinkedHashSet;

public class RemoveDuplicates {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter number of elements: ");
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        System.out.println("Array before Duplicates : ");
        for (int i = 0; i < n; i++) {
            System.out.println(i);
        }

        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for(int num : arr)
        {
            set.add(num);
        }

        System.out.println("Array after Duplicates : " + set);
    }
}
