package Strings_Characters;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class LongestWord {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter a sentence: ");
        String sentence = br .readLine();

        String[] words = sentence.split("\\s+");
        String longest = "" ;

        for(String w : words)
        {
            if(w.length() > longest.length())
            {
                longest = w;
            }
        }

        System.out.println("Longest Word : " +longest);
        System.out.println("Length : " + longest.length());


    }
}
