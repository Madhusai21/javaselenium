package AutomationTask;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class frames {
	public static void main (String args[]) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[text()='SwitchTo']")).click();
		driver.findElement(By.xpath("//a[text()='Frames']")).click();
		
		//frames 1	 
		WebElement f1=driver.findElement(By.xpath("//iframe[@name='SingleFrame']"));
		driver.switchTo().frame(f1);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Hello Sir");
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		
		//frame-2
		driver.findElement(By.linkText("Iframe with in an Iframe")).click();
		WebElement f2=driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
		driver.switchTo().frame(f2);
		WebElement text_f1=driver.findElement(By.xpath("//h5[text()='Nested iFrames']"));
		text_f1.getText();
		System.out.println("Nested frame text:"+text_f1);
		
		//frame -3 
		
		WebElement f3 = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
		driver.switchTo().frame(f3);
		driver.findElement(By.cssSelector("[type='text']")).sendKeys("Hello sir ..");
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		
		driver.findElement(By.linkText("Single Iframe")).click();
		
		//frame -4 
		WebElement f4 = driver.findElement(By.id("singleframe"));
		driver.switchTo().frame(f4);
		
		WebElement keys_f4 = driver.findElement(By.cssSelector("[type='text']"));
		keys_f4.sendKeys(Keys.CONTROL+"a");
		keys_f4.sendKeys(Keys.BACK_SPACE);
		keys_f4.sendKeys("Thank you sir...");
		Thread.sleep(2000);
		driver.quit();
	}

}
