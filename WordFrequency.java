package Logical_Thinking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

public class WordFrequency {
     public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter a sentence: ");
        String senetence = br.readLine().toLowerCase();

        String words[] = senetence.split("\\s+");
        HashMap<String , Integer> freq = new HashMap<>();

        for(String w : words)
        {
            if(freq.containsKey(w))
            {
                int count = freq.get(w);
                freq.put(w , count + 1);
            }else{
                freq.put(w, 1);
            }
          
        }


        System.out.println("Word frequencies:");
        for (String w : freq.keySet()) {
            System.out.println(w + " -> " + freq.get(w));
        }



     }
}
