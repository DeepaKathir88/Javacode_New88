package module1programs;

public class Animal {

		
	Animal(String name)
		{
			System.out.println("Animal");
		}
	
void makesound()
{ 
	System.out.println("Animal makes sound");
}
}

	class Dog extends Animal{
	Dog()
	{
		super("Monkey");
		super.makesound();
		System.out.println("Dog");
	}
	
		
public static void main(String[] args) 
{
	Dog d1= new Dog();

}
}
	

