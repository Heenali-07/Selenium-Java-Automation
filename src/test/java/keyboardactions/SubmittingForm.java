package keyboardactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SubmittingForm {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement username = driver.findElement(By.id("userName"));
		
		username.sendKeys("Heenali Raut",
							Keys.TAB, 
							"heenali@test.com",
							Keys.TAB,
							"Virar, Maharashtra"
							,Keys.TAB,
							"Same as Current Address"
							);
		WebElement submitbtn = driver.findElement(By.id("submit"));
		submitbtn.sendKeys(Keys.ENTER);
		
		WebElement name = driver.findElement(By.id("name"));
		String enteredName = username.getAttribute("value");
		if(name.getText().contains(enteredName))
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
