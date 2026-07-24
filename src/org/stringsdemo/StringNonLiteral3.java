package org.stringsdemo;

public class StringNonLiteral3 {

        public static void main(String[] args){

            String S1=new String("Nisha");
            String S2=new String("Rengan");
            String S3=new String("NishaRengan");

            System.out.println("Non-Literal String:");
            System.out.println(System.identityHashCode(S1));
            System.out.println(System.identityHashCode(S2));
            System.out.println(System.identityHashCode(S3));
        }
    }
