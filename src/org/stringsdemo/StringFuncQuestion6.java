package org.stringsdemo;
import java.util.Scanner;
public class StringFuncQuestion6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your Phone Number: ");
        String ph_no = s.next();
        if (ph_no.length() > 10) {
            System.out.println("Entered Phone number is Not Valid");
        } else {
            System.out.println("Entered Phone number is Valid");
        }
    }
}
