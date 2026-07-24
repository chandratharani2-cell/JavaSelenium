package org.stringsdemo;

import java.util.Scanner;

public class StringFuncQuestion53 {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("Enter your Email-id: " );
        String email_id = s.next();
        System.out.println(email_id.contains("@"));
    }
}
