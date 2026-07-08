package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CLickAndHold {

	public static void main(String[] args) 
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/selectable/");
		driver.manage().window().maximize();
		
		driver.switchTo().frame(0);
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement item1 = 
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[normalize-space()='Item 1']")));
		
		Actions act = new Actions(driver);
		
		act.clickAndHold(item1).pause(Duration.ofSeconds(2)).release().perform();
		
		String classSelected = item1.getAttribute("class");
		
		if(classSelected.contains("ui-selected"))
		{
			System.out.println("PASS : Item selected");
		}
		else
		{
			System.out.println("Fail : Item  not selected");
		}
		
		

	}

}
