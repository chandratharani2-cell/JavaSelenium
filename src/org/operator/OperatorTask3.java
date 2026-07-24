package org.operator;
import java.util.Scanner;
public class OperatorTask3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your Number : ");
        int n = s.nextInt();
        if ((n % 5) == 0) {
            System.out.println("The given number is divisible by 5");
        }
    }
}
