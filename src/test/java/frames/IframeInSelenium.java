package frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeInSelenium {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/nestedframes");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Switching to parent frame
		driver.switchTo().frame("frame1");
		
		WebElement ptext = driver.findElement(By.tagName("body"));
		System.out.println(ptext.getText());
		
		//WebElement childFrame = driver.findElement(By.xpath("//iframe[@srcdoc='<p>Child Iframe</p>']"));
		driver.switchTo().frame(0);
		
		WebElement ctext = driver.findElement(By.tagName("body"));
		System.out.println(ctext.getText());
		
		driver.switchTo().defaultContent();
		System.out.println("Back to main window");
		
		WebElement text = driver.findElement(By.tagName("h1"));
		System.out.println(text.getText());
		driver.quit();

	}

}
