package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/buttons");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		WebElement rightClickBtn = driver.findElement(By.id("rightClickBtn"));
		
		Actions act = new Actions (driver);
		
		act.contextClick(rightClickBtn).perform();
		
		WebElement passtext = driver.findElement(By.id("rightClickMessage"));
		
		if(passtext.getText().equals("You have done a right click"))
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
		
		
		driver.quit();
		

	}

}
