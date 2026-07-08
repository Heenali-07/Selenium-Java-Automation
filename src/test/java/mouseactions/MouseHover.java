package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://ecommerce-playground.lambdatest.io/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		WebElement myAccount = driver.findElement(By.linkText("My account"));
		WebElement login = driver.findElement(By.xpath("//span[normalize-space()='Login']"));
		
		//using Action class to  perform mouse hover actions:
		
		Actions act = new Actions(driver);
		
		//act.moveToElement(myAccount).moveToElement(login).click().build().perform();//For a single action chain, .build() is unnecessary.
		act.moveToElement(myAccount).click(login).perform();
		
		WebElement heading = driver.findElement(By.xpath("//h2[normalize-space()='Returning Customer']"));
		//String actualHeading = heading.getText();
		
		if(heading.getText().equals("Returning Customer"))
		{
			System.out.println("Actual Heading: "+heading.getText());
			
			System.out.println("Heading Verified!");
		}
		else
		{
			System.out.println("Heading verification failed...");
		}
		driver.quit();
	}

}
