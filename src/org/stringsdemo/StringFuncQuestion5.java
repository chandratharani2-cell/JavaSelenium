package org.stringsdemo;

import java.util.Scanner;

public class StringFuncQuestion5 {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("Enter your Email-id: " );
        String email_id = s.next();
        //System.out.println(email_id.contains("@"));
        if(email_id.contains("@"))
        {
            System.out.println("Entered Email_id is valid");
        }
        else
        {
            System.out.println("Entered Email_id is not valid");
        }
    }
}
