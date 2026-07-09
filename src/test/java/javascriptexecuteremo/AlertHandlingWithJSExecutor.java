package javascriptexecuteremo;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandlingWithJSExecutor {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("alert ('Welcome to JavaScriptExecutor Practice!');");
		Thread.sleep(2000);
		Alert jsAlert = driver.switchTo().alert();
		System.out.println("Alert Text: "+jsAlert.getText());
		jsAlert.accept();
		Thread.sleep(2000);
		driver.quit();

	}

}
