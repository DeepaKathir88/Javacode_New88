package module4programs;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class AmazonAutoSuggestion {

	public static void main(String[] args) throws InterruptedException	
	{

		WebElement e1 = driver.findElements(By.xpath("//input[5]"));
		e1.sendKeys("Shoe");
		Thread.sleep(3000);
		List<WebElement>list = driver.findElements(By.xpath("//div[@class='two-pane-results-container']/div/div"));
	    list.get(1).click();

	}

}
