package checkbox;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/?utm_source=chatgpt.com");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		List <WebElement> checkboxes =driver.findElements(By.xpath("//input[@class ='form-check-input' and @type ='checkbox']"));
		System.out.println("Total number of checkboxes: "+checkboxes.size());
		
		for(WebElement checkbox : checkboxes)
		{
			System.out.println("Checkbox value: "+checkbox.getAttribute("value"));
			if(!checkbox.isSelected())
				
			{
				checkbox.click();
			}
		}
		Thread.sleep(5000);
		driver.close();

	}

}
