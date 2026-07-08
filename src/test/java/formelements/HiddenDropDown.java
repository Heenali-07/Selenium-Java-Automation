package formelements;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDropDown {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		driver.findElement(By.xpath("//span[normalize-space()='PIM']")).click();
		
		driver.findElement(By.xpath("//div[6]//div[1]//div[2]//div[1]//div[1]//div[2]//i[1]")).click();
		// select single option 
		//driver.findElement(By.xpath("//span[normalize-space()='Chief Executive Officer']")).click();
		//Thread.sleep(5000);
		
		List<WebElement>options = driver.findElements(By.xpath("//div[@role='listbox']//span"));
		
		System.out.println("Total number of options: "+options.size());
		
		System.out.println("Printing all options ------------->");
		
		for(WebElement option : options)
		{
			System.out.println(option.getText());
		}
		

	}

}
