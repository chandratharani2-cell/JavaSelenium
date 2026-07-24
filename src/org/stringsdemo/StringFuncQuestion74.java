package org.stringsdemo;

import java.util.Scanner;

public class StringFuncQuestion74 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your Email id: ");
        String email_id = s.next();
        if (email_id.contains("gmail")) {
            System.out.println("Email id :" + email_id.replace("gmail","yahoo"));
        } else {
            System.out.println("Email id :" +email_id);
        }
    }
}