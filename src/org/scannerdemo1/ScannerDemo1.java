package org.scannerdemo1;
import java.util.Scanner;
public class ScannerDemo1 {
    static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your pin number: ");
        s.nextInt();
        System.out.println("Enter your account number: ");
        s.nextLong();
        System.out.println("Enter your name: ");
        s.next();
        System.out.println("Enter your Salary: ");
        s.nextDouble();
        System.out.println("Enter your Average: ");
        s.nextFloat();
        System.out.println("Enter your Gender: ");
        s.next().charAt(0);
        System.out.println("All the informations provided are correct(True/False)? ");
        s.nextBoolean();
    }
}
