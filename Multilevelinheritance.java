package module1programs;

class Vehicle
{
    void car()
    {
 System.out.println("I love to drive ");
    
}
}
class Bike extends Vehicle
{
	void race()
	{
	System.out.println("Bike for racing ");
}
}
public class Multilevelinheritance extends Bike {
	

	
	    
	public static void main(String[] args) {
	
		Bike b = new Bike();
		b. car();
		b.race();
	}

}

