package Strings_Characters;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ToggleCase {
      public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter a string : ");
        String str = br.readLine();

        StringBuilder toggled = new StringBuilder();

        for(int i =0; i < str.length() ; i++)
        {
            char ch = str.charAt(i);
            if(Character.isUpperCase(ch))
                toggled.append(Character.toLowerCase(ch));
            else if(Character.isLowerCase(ch))
                toggled.append(Character.toUpperCase(ch));
            else 
                toggled.append(ch);        
        }

            System.out.println("Toggled String : " + toggled);
      }
}
