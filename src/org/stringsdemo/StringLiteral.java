package org.stringsdemo;

public class StringLiteral {
    public static void main(String[] args){

        String S1="Nisha";
        String S2="Nisha";

        System.out.println("Literal String:");
        System.out.println(System.identityHashCode(S1));
        System.out.println(System.identityHashCode(S2));

    }
}
