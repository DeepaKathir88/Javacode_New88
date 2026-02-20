package module1programs;

public class thisconstructor {
	int id;
	String name;
	
	thisconstructor()
	{
		this(8,"deepa");
		System.out.println("this is non parametrized constructor");
		
		
	}

	thisconstructor( int id, String name)
	{
		this.id = id;
		this.name=name;
		System.out.println("this is parametrized constructor");
	}
	
	void display()
	{
		System.out.println("My id is:" + id);
		System.out.println("My name is:" + name);
	}
	public static void main(String[] args) {
		
		thisconstructor obj = new thisconstructor();
		obj.display();
	}

}
