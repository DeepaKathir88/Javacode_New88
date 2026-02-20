package module1programs;

public class Asssignment31matches {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String text = " Hello hello Java!";
boolean a =text.matches(".*Java.*");
System.out.println("Does the text contain 'Java'?" + a);
String b = text.replaceAll("Hello","Hi");
System.out.println("After replace All:"+b);
		
	}

}
