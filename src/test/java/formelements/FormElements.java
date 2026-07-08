package formelements;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FormElements {

	/**
	 * @param args
	 * @throws InterruptedException
	 */
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/selenium/web/web-form.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("my-text-id")).sendKeys("Sending Textt");
		driver.findElement(By.xpath("//input[@name = 'my-password']")).sendKeys("Password");
		driver.findElement(By.xpath("//textarea[@name ='my-textarea']")).sendKeys("text area input");
		//Thread.sleep(5000);
		WebElement isDisabled =driver.findElement(By.name("my-disabled"));
		System.out.println("Verify if form field is disabled:"+ isDisabled.isEnabled());
		//driver.quit();
		//select Dropdown
		WebElement dropdownelm= driver.findElement(By.xpath("//select[@name='my-select']"));
		Select dropdownobj = new Select(dropdownelm);
		dropdownobj.selectByContainsVisibleText("One");
		
		//capture options from dropdown
		
		List <WebElement> options =dropdownobj.getOptions();
		System.out.println(options.size());
		
		//printing options
		for(int i =0; i<options.size(); i++)
		{
			
			System.out.println(options.get(i).getText());
		}
		
		
	}

}
