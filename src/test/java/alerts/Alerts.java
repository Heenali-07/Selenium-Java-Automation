package alerts;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/?utm_source=chatgpt.com");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//simple alert -> ok button
		
		driver.findElement(By.id("alertBtn")).click();
		Thread.sleep(5000);
		
		Alert simplealert =driver.switchTo().alert();
		System.out.println("text on alert:"+simplealert.getText());
		simplealert.accept();
		
		//driver.quit();
		
		//Confirmation Alert: Cancel button
		
		driver.findElement(By.id("confirmBtn")).click();
		
		Alert confirmationAlert = driver.switchTo().alert();
		Thread.sleep(3000);
		System.out.println(confirmationAlert.getText());
		
		confirmationAlert.dismiss();
		
		//driver.close();
		
		//prompt Alert
		
		driver.findElement(By.id("promptBtn")).click();
		
		Alert promptAlert =driver.switchTo().alert();
		
		promptAlert.sendKeys("Heenali Raut");
		
		Thread.sleep(3000);
		promptAlert.accept();
		
		WebElement result =driver.findElement(By.xpath("//p[@id='demo']"));
		System.out.println("Result: "+result.getText());
		driver.quit();
	}

}
