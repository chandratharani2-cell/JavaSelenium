package org.stringsdemo;
import java.util.Scanner;
public class TwoDimenArray
{
    public static void main(String[] args)
    {
        Scanner s = new Scanner(System.in);
        int[][] user = new int[2][2];
        //int[][] user = new int[2][2];
        System.out.println("Enter your Number : ");
        for (int i=0; i<user.length; i++)
        {
            for (int j=0; j<user[i].length; j++)
            {
                user[i][j] = s.nextInt();
            }
        }
        System.out.println("\nYour 2D Array:");
        for(int i=0; i<user.length; i++)
        {
            for(int j=0; j<user[i].length; j++)
            {
               System.out.print(user[i][j] + " ");
            }
            System.out.println();

        }
    }
}


