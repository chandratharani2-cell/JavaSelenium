package org.stringsdemo;

public class StringFunctQuestion122{
    public static void main(String[] args){
        String s="Welcome to java class";
        String[] sp = s.split(("l"));
        for(int i = 0; i < sp.length; i++){
            System.out.println(sp[i]);
        }
    }
}
