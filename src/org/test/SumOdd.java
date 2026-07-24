package org.test;
public class SumOdd {
    public static void main(String[] args)
    {
        int i;
        int Sum = 0;
        for( i=1 ; i<=100 && i%2==1 ; i=i+2 )
        {
            //System.out.println(i);
            Sum = Sum + i;
           // System.out.println(Sum);
        }
        System.out.println(Sum);
    }
}
