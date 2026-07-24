package org.stringsdemo;

import java.util.Scanner;

public class StringFunctQuestion15 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int lowerCaseCount = 0;
        int upperCaseCount = 0;
        int numcount = 0;
        int specialcharacter = 0;
        System.out.print("Enter text: ");
        String str = s.nextLine();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                lowerCaseCount++;}
             else if (ch >= 'A' && ch <= 'Z') {
                upperCaseCount++;}
				else if (ch >='0'&& ch <= '9') {
                numcount++;}
                else {
                    specialcharacter++;}
            }
            System.out.println("Total Lowercase Characters: " + lowerCaseCount);
            System.out.println("Total UpperCase Characters: " + upperCaseCount);
            System.out.println("Total Number count : " + numcount);
            System.out.println("Total specialcharacter: " + specialcharacter);
        }
    }
