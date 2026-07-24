package org.stringsdemo;

import java.util.Scanner;

public class StringFuncQuestion54 {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("Enter your Phone Number: " );
        String ph_no = s.next();
        System.out.println(ph_no.matches("[0-9]+"));
//        if(ph_no.matches("[0123456789]")){
//        System.out.println("Enter Phone number is Valid");}
//        else{
//        System.out.println("Enter Phone number is Not Valid");}
       }
    }