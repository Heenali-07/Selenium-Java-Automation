package javascriptexecuteremo;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FinalJavaScriptExecutorDemo 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		//find locators
		WebElement username = driver.findElement(By.id("userName"));
		WebElement email = driver.findElement(By.id("userEmail"));
		WebElement currentAddress = driver.findElement(By.id("currentAddress"));
		WebElement submitbtn = driver.findElement(By.id("submit"));
		
		//Highlight all 3 text boxes
		js.executeScript("arguments[0].style.border='3px solid red';", username);
		js.executeScript("arguments[0].style.border='3px solid red';", email);
		js.executeScript("arguments[0].style.border='3px solid red';", currentAddress);
		
		//enter data usin jsexecutor
		js.executeScript("arguments[0].value='Heenali';", username);
		js.executeScript("arguments[0].value='bacd@gmail.com';", email);
		js.executeScript("arguments[0].value='Anupam Tower';", currentAddress);
		
		//scroll to submit button
		js.executeScript("arguments[0].scrollIntoView();",submitbtn);
		
		//Click submit button
		js.executeScript("arguments[0].click();", submitbtn);
		
		//scroll to output section and print 
		WebElement nameop= driver.findElement(By.id("name"));
		js.executeScript("arguments[0].scrollIntoView();", nameop);
		System.out.println(nameop.getText());
		System.out.println(driver.findElement(By.id("email")).getText());
		System.out.println(driver.findElement(By.id("currentAddress")).getText());
		
		//print page title
		String  pageTitle =(String)js.executeScript("return document.title;");
		System.out.println("Page title: "+pageTitle);
		
		//Page URL
		String pageURL = (String) js.executeScript("return document.URL;");
		System.out.println("Page URL: "+pageURL );
		
		//alert
		js.executeScript("alert ('Project Completed Successfully!');");
		Alert jsalert = driver.switchTo().alert();
		System.out.println(jsalert.getText());
		jsalert.accept();
		
		//refersh page
		js.executeScript("history.go(0);");
		
		driver.quit();
		
		
	}

}
