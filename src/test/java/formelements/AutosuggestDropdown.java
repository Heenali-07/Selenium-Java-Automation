package formelements;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutosuggestDropdown {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.name("q")).sendKeys("Selenium");
		
		List<WebElement> options=driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
		
		System.out.println("Size: "+options.size());
		System.out.println("List of suggested input------------------->");
		
		for(WebElement option : options)
		{
			System.out.println(option.getText());
			
			if(option.getText().equalsIgnoreCase("selenium testing"))
			{
				option.click();
				break;
			}
		}
		Thread.sleep(5000);
		
		driver.quit();
	}

}
