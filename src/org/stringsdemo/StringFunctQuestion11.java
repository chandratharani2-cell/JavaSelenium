package org.stringsdemo;

public class StringFunctQuestion11{
    public static void main(String[] args){

       String s1="Nisha";
       String s2="Nisha";

       System.out.println("\n Literal String:");
       System.out.println(System.identityHashCode(s1));
       System.out.println(System.identityHashCode(s2));

        String s3=new String("Nisha");
        String s4=new String("Nisha");
        System.out.println("\n Non-Literal String:");
        System.out.println(System.identityHashCode(s3));
        System.out.println(System.identityHashCode(s4));

        String s5=new String("Nisha");
        String s6=new String("Rengan");
        String s7=new String("NishaRengan");
        System.out.println("\n Non-Literal String:");
        System.out.println(System.identityHashCode(s5));
        System.out.println(System.identityHashCode(s6));
        System.out.println(System.identityHashCode(s7));

        String s8="Nisha";
        String s9="Rengan";
        String s10="NishaRengan";
        System.out.println("\n Literal String:");
        System.out.println(System.identityHashCode(s8));
        System.out.println(System.identityHashCode(s9));
        System.out.println(System.identityHashCode(s10));

    }
    }

