package Strings_Characters;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;

public class PangramChecker {
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter a sentence: ");
        String sentence = br.readLine().toLowerCase();

        HashSet<Character> letters = new HashSet<>();

        for(int i =0; i<sentence.length(); i++)
        {
            char ch = sentence.charAt(i);
            if(ch >= 'a' && ch <= 'z')
             letters.add(ch);
        }


        if(letters.size() == 26 )
         System.out.println("The sentence is a Pangram.");
         else
          System.out.println("Not a Pangram. ");
    }

}
