package javascriptexecuteremo;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RefreshPageUsingJS {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String title =(String)js.executeScript("return document.title;");
		System.out.println("Title before refresh: "+title);
		js.executeScript("history.go(0);");
		String titleAfterRefresh = (String) js.executeScript("return document.title;");
		System.out.println("Title after refresh: "+titleAfterRefresh);
		driver.quit();

	}

}
