package waits;



import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumWaits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.leafground.com/waits.xhtml");
		driver.manage().window().maximize();
		
		// Global Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
		driver.findElement(By.xpath("(//span[text()='Click'])[1]")).click();
		
		// Explicit wait
		
		// Step 1: Step the time duration
		
		/* WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		// Step 2: Set the condition to wait
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[text()='I am here'])[1]")));
		
		WebElement ele = driver.findElement(By.xpath("(//span[text()='I am here'])[1]"));
		
		System.out.println(ele.isDisplayed());
		
		*/
	
		// Fluent Wait
		
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(1))
				.pollingEvery(Duration.ofMillis(500))
				.withMessage("Increase the wait time")
				.ignoring(NoSuchElementException.class);
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[text()='I am here'])[1]")));
		
		WebElement ele = driver.findElement(By.xpath("(//span[text()='I am here'])[1]"));
		
		System.out.println(ele.isDisplayed());
		
		
	
	}

}
