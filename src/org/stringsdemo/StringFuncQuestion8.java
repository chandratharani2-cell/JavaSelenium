package org.stringsdemo;

import java.util.Scanner;

public class StringFuncQuestion8 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);

        System.out.println("Enter your word S1: ");
        String s1 = s.next();

        System.out.println("Enter your word S2: ");
        String s2 = s.next();

        String s3 = "WelcomE";

        System.out.println(s1.toLowerCase());
        System.out.println(s2.toUpperCase());
        System.out.println(s3.toUpperCase());
    }
}

