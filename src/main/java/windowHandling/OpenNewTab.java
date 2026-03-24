package windowHandling;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenNewTab {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Windows.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		
		// Open New Tab
		
		((JavascriptExecutor)driver).executeScript("window.open();", "");
		
		
		Set<String> windowHandles = driver.getWindowHandles(); // The first window is generally index 0		
		List<String> windows = new ArrayList<String>(windowHandles);
		driver.switchTo().window(windows.get(1));
		
		// Navigate to another site in new tab
		
		driver.get("https://www.guvi.in");
		driver.close();
		
		driver.switchTo().window(windows.get(0));
		
		System.out.println(driver.getTitle());
	}

}
