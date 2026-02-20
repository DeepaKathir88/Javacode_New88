package module1programs;

import java.util.Arrays;
import java.util.Scanner;

public class Reverseorderarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		{
            int array1[]=new int[4];
            array1[0]=100;
            array1[1]=120;
            array1[2]=500;
            array1[3]=540;
    //        array1[4]=;

            int array2[]=new int[array1.length];

            for(int i=0,j=array2.length-1;i<array1.length;i++,j--)
            {
            array2[j]=        array1[i];

            }
            System.out.print("Inout ARray:->");
            System.out.println(Arrays.toString(array1));
            System.out.print("Output ARray:->");
            System.out.println(Arrays.toString(array2));        
    }
}

	}


