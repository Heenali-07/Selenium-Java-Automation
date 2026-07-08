package keyboardactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendKeyTab {

	public static void main(String[] args) 
	{
		WebDriver driver= new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement username = driver.findElement(By.id("userName"));
		
		Actions act = new Actions(driver);
		
		act.sendKeys(username,"Heenali")
		.sendKeys(Keys.TAB)
		.sendKeys("ABC@gmail.com")
		.sendKeys(Keys.TAB)
		.sendKeys("Virar, Maharashtra")
		.sendKeys(Keys.TAB)
		.sendKeys("Mumbai, Maharashtra")
		.perform();

	}

}
