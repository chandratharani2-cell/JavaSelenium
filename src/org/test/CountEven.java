package org.test;
public class CountEven {
    public static void main(String[] args) {
        int i;
        int Count = 0;
        for ( i = 1 ; i <= 100; i++ ) {
            if (i % 2 == 0)
            {
                Count++;
            }
            //System.out.println(Count);
        }
        System.out.println(Count);
    }
}