package org.operator;
import java.util.Scanner;
public class OperatorTask8 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your number : ");
        int a = s.nextInt();
        if (a >= 0) {
            System.out.println("The number is positive");
        }
        else {
            System.out.println("The number is negative");
        }
    }
}