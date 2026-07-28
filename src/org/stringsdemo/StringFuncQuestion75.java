//package org.stringsdemo;
//
//import java.util.Scanner;
//
//public class StringFuncQuestion75 {
//    public static void main(String[] args) {
//        Scanner s = new Scanner(System.in);
//        System.out.println("Enter your Address: ");
//        String address = s.nextLine();
//        String[] sp = address.split(",");
//        for (int i = 0; i < sp.length; i++) {
//            System.out.println(sp[i]);
//        }
//        if (address.toLowerCase().matches("pincode[0-9]+")) {
//            System.out.println("Entered Address : " + address.replaceAll("pincode ", " "));
//        } else {
//            System.out.println("Entered Address : " + address);
//        }
//    }
//}
package org.stringsdemo;
import java.util.Scanner;
public class StringFuncQuestion75 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your Address: ");
        String address = s.nextLine();
        String[] words = address.toLowerCase().split(",");
        String word1 = words[0];
        String word2 = words[1];
        String word3 = words[2];
        String word4 = words[3];
        //System.out.println("First variable: " + word1);
        //System.out.println("Second variable: " + word2);
        //System.out.println("Third variable: " + word3);
        //System.out.println("Fourth variable: " + word4);
        if(word4.contains("pincode")) {
            System.out.println(("Address : ") + word1 + "," + word2 + "," + word3 + "." + word4.replaceAll(word4, " "));
        }
    }
}