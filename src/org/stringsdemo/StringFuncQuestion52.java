package org.stringsdemo;

import java.util.Scanner;

public class StringFuncQuestion52 {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("Enter your Address: " );
        String address = s.nextLine();
        if(address.toLowerCase().contains("pincode"))
        {
            System.out.println("Entered Address is valid");
        }
        else
        {
            System.out.println("Entered Address is not valid");
        }
    }
}

