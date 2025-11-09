package Strings_Characters;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class AnagramChecker  {
    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        
        System.out.print("Enter first string: ");
        String str1 = br.readLine().replaceAll("\\s", "").toLowerCase();

        System.err.println("Enter second String : ");
        String str2 = br.readLine().replaceAll("\\s", "").toLowerCase();

        if(str1.length() != str2.length())
        {
            System.err.println("Not anagrams. ");
            return;
        }

        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if(Arrays.equals(arr1, arr2))
        
            System.err.println("Strings are Anagrams");
        else
        System.err.println("Strimgs are not Anagrams");

    }
}
