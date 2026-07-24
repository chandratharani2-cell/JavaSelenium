package org.operator;
import java.util.Scanner;
public class OperatorTask9 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your Marks : ");
        int n = s.nextInt();
        if (n>=35)
        {
            System.out.println("The student is PASSED ");
        }
        else
        {
            System.out.println("The student is FAILED ");
        }
    }
}
