package locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsSample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		
		// Locate using ID
		
		WebElement ele = driver.findElement(By.id("twotabsearchtextbox"));
		ele.sendKeys("Mobile",Keys.ENTER);
	
		
		// Locate using class name - will not accept compound class name i.e class name value that has space in between
		
		//driver.findElement(By.className("nav-input nav-progressive-attribute")).sendKeys("Laptop");
		
		// Locate using tagname
	
		//driver.findElement(By.tagName("input")).sendKeys("");
		
		// Using Xpath
		WebElement input = driver.findElement(By.xpath("(//input)[5]"));
		input.clear();
		input.sendKeys("Laptop",Keys.ENTER);
		
		// Locate using name attribute
		
		WebElement input1 = driver.findElement(By.name("field-keywords"));
		input1.clear();
		input1.sendKeys("Headphones",Keys.ENTER);
		
		// Example for Link Text
		
		driver.findElement(By.linkText("Bestsellers")).click();
		
		// Example for partial link text
		
		driver.findElement(By.partialLinkText("Today's")).click();
		
		// Using css selector - id
		
		driver.findElement(By.cssSelector("#twotabsearchtextbox")).sendKeys("Mouse");
		
		// By class name
		
		driver.findElement(By.cssSelector(".nav-input nav-progressive-attribute")).sendKeys("Bangles");
		
		// By Tag name
		
		driver.findElement(By.cssSelector("input")).sendKeys("Lipstick");
		
		
		// Using parent child
		
		driver.findElement(By.cssSelector("div > input"));
		
		// Using Starts with ^
		
		driver.findElement(By.cssSelector("input[id^='twotab']"));
		
		// Using end wish $
		
		driver.findElement(By.cssSelector("input[id$='textbx']"));
		
		// Using contains *
		driver.findElement(By.cssSelector("input[class*='nav-input']"));
		
		// Using index
		
		/* <ul>
		 * 	<li>Item 1</li>
		 * 	<li>Item 2</li>
		 * 	<li>Item 3</li>
		 * </ul>
		 */
		driver.findElement(By.cssSelector("ul li:nth-child(2)"));
	}

}
