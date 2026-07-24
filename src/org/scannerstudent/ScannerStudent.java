package org.scannerstudent;
import java.util.Scanner;
public class ScannerStudent {
    static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your studentId: ");
        s.nextInt();
        System.out.println("Enter your Student Name: ");
        s.next();
        System.out.println("Enter your Mark1: ");
        int mark1 = s.nextInt();
        System.out.println("Enter your Mark2: ");
        int mark2 = s.nextInt();
        System.out.println("Enter your Mark3: ");
        int mark3 = s.nextInt();
        System.out.println("Enter your Mark4: ");
        int mark4 = s.nextInt();
        System.out.println("Enter your Mark5: ");
        int mark5 = s.nextInt();
        System.out.println("Total Marks: ");
        int total = mark1+mark2+mark3+mark4+mark5;
        System.out.println("Total Marks:  " + total );
        int average =total / 5 ;
        System.out.println("Average Marks for the 5 subject:  " + average);
    }
}
