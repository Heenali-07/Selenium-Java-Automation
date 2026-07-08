package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Slider {

	public static void main(String[] args) throws InterruptedException 
	{
		//Open URL
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/slider");
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		//Finding slider webelement 
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement slider =wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("slider")));		
		
		//Get slider value befor drag
		String beforeValue = slider.getAttribute("value");
		 System.out.println("Slider Value Before : " + beforeValue);
		 
		Actions act = new Actions(driver);
		
		act.dragAndDropBy(slider, 75, 0).perform();// here 75 does not mean that slider will go to 75 but it means that slider will move 75 pixel 		
		
		  // Get Slider Value After Moving
        String afterValue = slider.getAttribute("value");
        System.out.println("Slider Value After  : " + afterValue);

        // Verification
        if (!beforeValue.equals(afterValue)) {
            System.out.println("PASS : Slider moved successfully.");
        } else {
            System.out.println("FAIL : Slider did not move.");
        }

        driver.quit();
		
		driver.quit();
		

	}

}
