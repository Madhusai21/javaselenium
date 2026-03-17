package AutomationTask;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class drop_downs {
	public static void main(String args[]) throws InterruptedException {
		
		WebDriver driver ;
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement s=driver.findElement(By.xpath("//select [@id='country']"));
		s.click();
		Select s2 = new Select(s);
		s2.selectByIndex(5);
		Thread.sleep(3000);
		driver.quit();
	}

}
