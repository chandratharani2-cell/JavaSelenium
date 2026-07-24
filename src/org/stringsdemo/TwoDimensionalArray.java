package org.stringsdemo;

public class TwoDimensionalArray {
    static void main() {
        String [][] employee = new String [2][2];
        employee[0][0]="Renu";
        employee[0][1]="Renu@1234";

        employee[1][0]="Muthu";
        employee[1][1]="Muthu@1234";

        System.out.println(employee[1][1]);
    }
}
