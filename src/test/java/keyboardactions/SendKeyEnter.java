package keyboardactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendKeyEnter {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.wikipedia.org/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement searchBox = driver.findElement(By.id("searchInput"));
		
		//searchBox.sendKeys("Laptop");
		//searchBox.sendKeys(Keys.ENTER);
		
		Actions act = new Actions(driver);
		
		act.sendKeys(searchBox,"Selenium").sendKeys(Keys.ENTER).perform();
		
		WebElement heading = driver.findElement(By.xpath("//h1[@id=\"firstHeading\"]"));
		if(heading.getText().equals("Selenium"))
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
		Thread.sleep(5000);
		
		driver.quit();

	}

}
