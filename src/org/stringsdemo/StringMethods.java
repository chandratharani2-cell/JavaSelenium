package org.stringsdemo;

public class StringMethods {
    public static void main(String[] args)
    {
        String s="Crochet Class 05300700";
        String a="    Wonder  Ful    ";
        System.out.println("Size of given string: "+s.length());
        System.out.println("Index of given string: "+(s.length()-1));
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());
        System.out.println(s.startsWith("Cro"));
        System.out.println(s.endsWith("lass"));
        System.out.println(s.contains("che"));
        System.out.println(s.replace('c','*'));
        System.out.println(s.replace("Crochet","Knitting"));
        System.out.println(s.replaceAll("Crochet Class","Sewing Class"));
        System.out.println(a.trim());
        System.out.println(s.charAt(14));
        System.out.println(a.charAt(9));
        System.out.println(s.indexOf('c'));
        System.out.println(a.indexOf('s'));
        System.out.println(a.lastIndexOf('l'));
    }
}
