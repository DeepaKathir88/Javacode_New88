package module1programs;

public class Childclass {
	
	void launchbrowser()
	{
		System.out.println("Launch the browser");
	}
	
	void login()
	{
		System.out.println("Login to application");
	}
	
	static void Access()
	{
		System.out.println("Able to access application");
	}
	
	static void closebrowser()
	{
		System.out.println("Close the browser");
	}
	

	public static void main(String[] args) 
	{
		Childclass m1 = new Childclass();
		m1.launchbrowser();
		m1.login();
		Access();
		closebrowser();
		
// TODO Auto-generated method stub

	}

}
