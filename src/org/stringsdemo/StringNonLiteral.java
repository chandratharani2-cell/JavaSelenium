package org.stringsdemo;

public class StringNonLiteral {

        public static void main(String[] args){

            String S1=new String("Nisha");
            String S2=new String("Nisha");

            System.out.println(" Non-Literal String:");
            System.out.println(System.identityHashCode(S1));
            System.out.println(System.identityHashCode(S2));

        }
    }