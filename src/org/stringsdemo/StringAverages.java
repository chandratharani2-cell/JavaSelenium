package org.stringsdemo;
public class StringAverages {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int sum = 0;
        int avg = 0;
        // for (int i=0; i < a.length; i++ )
        // {
        //  sum += a[i];
        for (int j : a) {
            sum += j;
            avg = sum/10;
        }
        System.out.println(sum);
        System.out.println(avg);
    }
}
