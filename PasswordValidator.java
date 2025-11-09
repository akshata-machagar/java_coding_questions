package Logical_Thinking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PasswordValidator {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter password: ");
        String password = br.readLine();

        boolean hasupper = false, haslower=false,hasDigit = false, hasSpecial = false;

        for (char c : password.toCharArray())
        {
            if(Character.isUpperCase(c))
            {
                hasupper = true;
            }else if(Character.isLowerCase(c))
            {
                haslower=true;

            }else if (Character.isDigit(c)) {
                hasDigit = true;
                
            }else if ("!@#$%^&*()".indexOf(c) != -1) {
                hasSpecial = true;
            }

        }

         if (password.length() >= 8 && hasupper && haslower && hasDigit && hasSpecial) {
            System.out.println("Strong password");
        } else {
            System.out.println("Weak password");
        }

    }    
}
