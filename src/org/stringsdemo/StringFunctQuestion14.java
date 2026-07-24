package org.stringsdemo;
import java.util.Scanner;
public class StringFunctQuestion14 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String alpha = s.nextLine().toLowerCase();
        int vowels = 0;
        int consonants = 0;
        for (int i = 0; i < alpha.length(); i++) {
            char ch = alpha.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowels++;
            } else {
                consonants++;
            }
        }
        System.out.println("Total Vowels: " + vowels);
        System.out.println("Total Consonants: " + consonants);
    }
}
