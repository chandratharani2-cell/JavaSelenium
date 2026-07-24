package org.stringsdemo;

public class StringLiteral3 {

        public static void main(String[] args){

            String S1="Nisha";
            String S2="Rengan";
            String S3="NishaRengan";

            System.out.println("Literal String:");
            System.out.println(System.identityHashCode(S1));
            System.out.println(System.identityHashCode(S2));
            System.out.println(System.identityHashCode(S3));
        }
    }