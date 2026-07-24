package org.operator;
import java.util.Scanner;
public class OperatorTask6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your number : ");
        int n = s.nextInt();
        if ( (n % 2) == 0 )
        {
            System.out.println("The entered number " +n+ " is EVEN. " );
        }
        else
        {
            System.out.println("The entered number " +n+ " is ODD. " );
        }
    }
}
