package org.operator;
import java.util.Scanner;
public class OperatorTask10 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your Number : ");
        int n = s.nextInt();
        if ( (n % 10) == 0 )
        {
            System.out.println("The given number " +n+ " is divisible by 10." );
        }
        else
        {
            System.out.println("The given number " +n+ " is not divisible by 10.");
        }
    }
}
