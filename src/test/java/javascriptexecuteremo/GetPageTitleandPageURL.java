	package javascriptexecuteremo;
	
	import java.time.Duration;
	
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	
	public class GetPageTitleandPageURL {
	
		public static void main(String[] args) 
		{
			WebDriver driver = new ChromeDriver();
			driver.get("https://demoqa.com/text-box");
			driver.manage().window().maximize();
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			
			String title = (String) js.executeScript("return document.title;");
			System.out.println("Page title: "+title);
			
			String pageURL = (String) js.executeScript("return document.URL;");
			System.out.println("Page URL: " +pageURL);
			
			driver.quit();
	
		}
	
	}
