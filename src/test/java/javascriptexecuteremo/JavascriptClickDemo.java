package javascriptexecuteremo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptClickDemo {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/buttons");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement clickMe = driver.findElement(By.xpath("//button[text()='Click Me']"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].scrollIntoView();", clickMe);
		
		js.executeScript("arguments[0].click();", clickMe);
		
		WebElement dynamicmsg =driver.findElement(By.id("dynamicClickMessage"));
		System.out.println(dynamicmsg.getText());
		
		Thread.sleep(2000);
		
		driver.quit();

	}

}
