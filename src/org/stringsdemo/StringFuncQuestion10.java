package org.stringsdemo;
import java.util.Scanner;
public class StringFuncQuestion10 {
    public static void main(String[] args) {
        Scanner s =  new Scanner(System.in);
        System.out.println("Enter the input string s1: " );
        String s1 = s.next();
        System.out.println("Enter the input string s2: ");
        String s2 = s.next();

       // System.out.println(s1.compareTo(s2));

        if( (s1.compareTo(s2)) == 0)
        {
            System.out.println("Both the Strings are same "  +(s1.compareTo(s2)));
        }
        else
        {
            System.out.println("Both the Strings are not same "  +(s1.compareTo(s2)));
        }
        }
    }


