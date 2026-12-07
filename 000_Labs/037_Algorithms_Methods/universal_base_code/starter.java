/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
        int[] arr = {5,10,15,20,25};
        toStringArray(arr);
        System.out.println ("average= " + getArrayAverage(arr));
    }
    public static void toStringArray(int[]arr)
    {
        for (int i = 0; i < arr.length; i = i + 1)
        {
        System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static int getArrayAverage(int[]arr)
    {
        int sum=0;
        for (int i=0; i<arr.length; i=i+1)
        {
            sum=sum+arr[i];
        }
        return sum/arr.length;
    }
}

