package module1programs;

import java.util.Arrays;
import java.util.Scanner;

public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner S1 = new Scanner(System.in);
System.out.println("Please enter the size of Array");
int[] rollno = new int[S1.nextInt()];
for(int i=0;i<rollno.length;i++)
{
	System.out.println("Please enter the Array value at indexing->" +i);
	rollno[i] = S1.nextInt();
}
System.out.println("Your final Array is->");
System.out.println(Arrays.toString(rollno));
S1.close();
	}

}
