package org.test;

import java.util.Scanner;
public class AgeVerify {
    public static void main(String[] args)
    {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your age: " );
        int i= s.nextInt();
        if(i>=18)
        {
            System.out.println("Your are eligible to vote");
        }
        else
        {
            System.out.println("Your are Not eligible to vote");
        }
    }
}