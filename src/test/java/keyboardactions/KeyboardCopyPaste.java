package keyboardactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardCopyPaste {

	public static void main(String[] args) throws InterruptedException
	{
WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement currentAddress = driver.findElement(By.id("currentAddress"));
		
		Actions act = new Actions(driver);
		act.sendKeys(currentAddress, "Virar, Maharashtra").
		keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL)
		.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL)
		.sendKeys(Keys.TAB)
		.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
		
		//Thread.sleep(5000);
		//driver.findElement(By.id("submit")).click();
		//submitbtn.sendKeys(Keys.ENTER);
		
		WebElement permanentAddress = driver.findElement(By.id("permanentAddress"));
		
		if(currentAddress.getAttribute("value").equals(permanentAddress.getAttribute("value")))
			{ 
				System.out.println("Pass");
				}
		else
		{
			System.out.println("Fail");
		}
		
		
	}

}
