
package org.stringsdemo;

import java.util.Scanner;

public class StringFuncQuestion75 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your Address: ");
        String address = s.nextLine();
        String[] sp = address.split(",");
        for (int i = 0; i < sp.length; i++) {
            System.out.println(sp[i]);
        }
        if (address.toLowerCase().matches("pincode[0=9]+")) {
            System.out.println("Entered Address : " + address.replaceAll("pincode ", " "));
        } else {
            System.out.println("Entered Address : " + address);
        }
    }
}