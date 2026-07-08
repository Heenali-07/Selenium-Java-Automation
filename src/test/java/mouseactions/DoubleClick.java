package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/buttons");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	
		WebElement doubleClickbtn = driver.findElement(By.id("doubleClickBtn"));
		
		Actions act = new Actions(driver);
		
		act.doubleClick(doubleClickbtn).perform();// no need to use click as we are double clicking on button 
		
		WebElement result =driver.findElement(By.id("doubleClickMessage"));
		System.out.println(result.getText());
		
		driver.quit();
	}

}
