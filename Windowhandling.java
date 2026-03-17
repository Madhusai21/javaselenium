package AutomationTask;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowhandling {
	public static void main(String args[]) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[@href='http://www.orangehrm.com']")).click();
		Thread.sleep(2000);
		Set<String> WinID = driver.getWindowHandles();
		for(String Wins:WinID) {
			String title = driver.switchTo().window(Wins).getTitle();
			System.out.println(title);
			if(title.equals("OrangeHRM")) {
				driver.close();
			}
		}
		
		driver.quit();
		
	}

}
