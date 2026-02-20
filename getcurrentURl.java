package module4programs;

import org.openqa.selenium.chrome.ChromeDriver;

public class getcurrentURl {

	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://WWW.flipkart.com/");
		String title = driver.getTitle();
		System.out.println(title);
		Thread.sleep(3000);		
		
		String url = driver.getCurrentUrl();
		System.out.println(url);
		driver.close();
		
		// TODO Auto-generated method stub

	}

}
