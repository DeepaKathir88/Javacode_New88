package module4programs;

import org.openqa.selenium.chrome.ChromeDriver;

public class Titleofthepage {

	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://WWW.flipkart.com/");
		String title = driver.getTitle();
		System.out.println(title);
		driver.close();
		
		// TODO Auto-generated method stub

	}

}
