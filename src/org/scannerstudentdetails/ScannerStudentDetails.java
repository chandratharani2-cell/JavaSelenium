package org.scannerstudentdetails;

import java.util.Scanner;

public class ScannerStudentDetails {

    static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your StudentDept: ");
        s.nextLine();
        System.out.println("Enter your studentId: ");
        s.nextInt();
        System.out.println("Enter your Student Name: ");
        s.next();
        System.out.println("Enter your StudentEmail: ");
        s.next();
        System.out.println("Enter your StudentPhoneno: ");
        s.nextLong();
        System.out.println("Enter your StudentGender: ");
        s.next().charAt(0);
        System.out.println("Enter your StudentCity: ");
        s.next();
    }
}

