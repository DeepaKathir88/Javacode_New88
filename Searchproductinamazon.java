package module4programs;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Searchproductinamazon {

	public static void main(String[] args) throws InterruptedException  
	
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://WWW.amazon.in/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("toys");
		driver.findElement(By.id("nav-search-submit-button")).click();
		// TODO Auto-generated method stub

	}

}
