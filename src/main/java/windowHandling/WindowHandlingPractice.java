package windowHandling;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlingPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Windows.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		
		driver.findElement(By.xpath("(//button[contains(text(),'click')])[1]")).click();
		
		// To get the window address
		
		String currentWindowAddress= driver.getWindowHandle();
		System.out.println("Current Window Address "+currentWindowAddress);
		
		// Get set of Windows
		
		Set<String> windowHandles = driver.getWindowHandles(); // The first window is generally index 0
		
		// Convert Set to List
		
		List<String> windows = new ArrayList<String>(windowHandles);
		
		// Pick the particular window and switch to it
		
		driver.switchTo().window(windows.get(1));
		
		//  Validate the switch 
		
		String title = driver.getTitle();
		System.out.println(title);
		
		// To get the window address
		
		String afterSwitchWindowAddress= driver.getWindowHandle();
		System.out.println("Current Window Address "+afterSwitchWindowAddress);
	}

}
