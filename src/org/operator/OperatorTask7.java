package org.operator;
import java.util.Scanner;
public class OperatorTask7 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your Age : ");
        int a = s.nextInt();
        if (a >= 18) {
            System.out.println("The person is ELIGIBLE to vote");
        }
        else {
            System.out.println("The person is NOT ELIGIBLE to vote");
        }
    }
}