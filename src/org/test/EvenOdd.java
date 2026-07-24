package org.test;
import java.util.Scanner;
public class EvenOdd {
    public static void main(String[] args)
    {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your number: " );
        int i= s.nextInt();
        if(i%2==0)
        {
            System.out.println("The number your entered is EVEN");
        }
        else
        {
            System.out.println("The number your entered is ODD");
        }
    }
}
