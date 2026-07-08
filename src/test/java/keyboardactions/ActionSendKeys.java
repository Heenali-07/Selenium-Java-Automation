package keyboardactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ActionSendKeys {

	public static void main(String[] args) 
	{
		WebDriver driver= new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement username = driver.findElement(By.id("userName"));
		WebElement useremail = driver.findElement(By.id("userEmail"));
		WebElement submitbtn = driver.findElement(By.id("submit"));
		Actions act = new Actions(driver);
		
		
		act.sendKeys(username, "Heenali").sendKeys(useremail, "Heena@success.com").perform();
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript(
		    "arguments[0].scrollIntoView({block:'center'});",
		    submitbtn);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.elementToBeClickable(submitbtn));

		submitbtn.click();
		System.out.println(submitbtn.isDisplayed());
		System.out.println(submitbtn.isEnabled());
		//submitbtn.click();
		String actualname=username.getAttribute("value");
		String actualemail=useremail.getAttribute("value");
		
		String name= driver.findElement(By.id("name")).getText();
		String email=driver.findElement(By.id("email")).getText();
		
		if (name.contains(actualname) && email.contains(actualemail))
		{
			System.out.println("Pass:displayed successfully!");
		}
		else
		{
			System.out.println("Fail");
		}
		
		
		
		
		

	}

}
