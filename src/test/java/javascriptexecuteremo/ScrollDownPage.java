package javascriptexecuteremo;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDownPage {

	public static void main(String[] args) throws InterruptedException 
	
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("window.scrollBy(0,700);");
		
		System.out.println("Scrolled down successfully");
		
		Thread.sleep(5000);
		
		js.executeScript("window.scrollTo(0,document.body.scrollHeight);");
		System.out.println("Scrolled to bottom successfully");
		
		Thread.sleep(5000);
		
		js.executeScript("window.scrollTo(0,0);");
		System.out.println("Scrolled to top successfully");
		Thread.sleep(5000);
		driver.quit();

	}

}
