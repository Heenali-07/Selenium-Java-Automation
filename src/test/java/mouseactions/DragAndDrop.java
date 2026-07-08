package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DragAndDrop {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		//using explicit wait 
		
		driver.switchTo().frame(0);
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		//wait for sourcr
		WebElement source = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("draggable")));
		
		//wait for target
		
		WebElement target =wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("droppable"))); 
		//		(By.id("droppable"));
		
		Actions act = new Actions(driver);
		
		System.out.println("Source displayed: " + source.isDisplayed());
		System.out.println("Target displayed: " + target.isDisplayed());
		
		act.dragAndDrop(source, target).perform();
		
		//act.clickAndHold(source).moveToElement(target).release().perform();
		
		WebElement result =driver.findElement(By.xpath("//p[normalize-space()='Dropped!']"));
		
//		act.clickAndHold(source)
//		   .pause(Duration.ofSeconds(1))
//		   .moveToElement(target)
//		   .pause(Duration.ofSeconds(1))
//		   .release()
//		   .perform();
		
		System.out.println(result.getText());
		
		Thread.sleep(5000);
		driver.quit();
	}

}
