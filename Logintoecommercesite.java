package module4programs;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logintoecommercesite {

	public static void main(String[] args)throws InterruptedException 
	
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://WWW.amazon.in/");
		Thread.sleep(2000);
		// TODO Auto-generated method stub
		driver.manage().window().maximize();
		//driver.findElement(By.id("email")).sendKeys("deepa.tpt8@gmail.com");
		//driver.findElement(By.id("pass")).sendKeys("nithran@123");
		driver.findElement(By.name("login")).click();
	}

		// TODO Auto-generated method stub

	}

