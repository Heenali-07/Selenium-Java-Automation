package javascriptexecuteremo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HighlightElement {

	public static void main(String[] args) throws InterruptedException 
	
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//finding fullname element
		
		WebElement fullName = driver.findElement(By.id("userName"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].style.border='4px solid red';", fullName);
		Thread.sleep(5000);
		
		fullName.sendKeys("Heenali Raut");
		Thread.sleep(5000);
		
		System.out.println("Highlighted the text box and entered the name successfully.");
		driver.quit();
	}

}
