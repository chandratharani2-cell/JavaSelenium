package org.stringsdemo;

public class StringFuncQuestion2 {
    public static void main(String[] args)
    {
        String s="GreensTechnology";
        String s1="SeleniumAutomationtool";
        String s2="Velmurugan";
        String s3="j a v a p r o g r a m ";
        String s4="9095484678";
        System.out.println("Given String s: " +s);
        System.out.println("Last Index of given string: "+s.lastIndexOf('s'));
        System.out.println("Given String s1: " +s1);
        System.out.println("Index of the given character: "+s1.indexOf('o'));
        System.out.println("Given String s2: " +s2);
        System.out.println("Index of the given character: "+s2.indexOf('n'));
        System.out.println("Given String s3: " +s3);
        System.out.println("Index of the given string: "+s3.lastIndexOf( " "));
        System.out.println("Given String s4: " +s4);
        System.out.println("Index of the given number: "+s4.indexOf('8'));
    }
}