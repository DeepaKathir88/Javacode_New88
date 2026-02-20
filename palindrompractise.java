package module1programs;
 
import java.util.Scanner;
 
public class palindrompractise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter a string:");
    String original = sc.nextLine();
	
	StringBuilder sb = new StringBuilder(original);
	String reversed = sb.reverse().toString();
	if (original.equals  (reversed))
	{
		System.out.println("Its is a palindrome string");
	}
	else
	{
		System.out.println("Its is not a palindrome string");
	}
}
}
