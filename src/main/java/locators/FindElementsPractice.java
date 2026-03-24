package locators;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		
		List<WebElement> menuItems = driver.findElements(By.xpath("//a[@class='nav-']"));
		
		System.out.println(menuItems.size());
		for(WebElement ele : menuItems) {
			
			System.out.println(ele.getText());
		}
		
	}

}
