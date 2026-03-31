package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Xpath {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		
		String Url = "https://www.toolsqa.com/selenium-training?q=banner#enroll-form";
		driver.get(Url);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys("Nawab");
		driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys("shaikh");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Send']")).click();
		Thread.sleep(2000);
		driver.quit();
		
		
		
	}

}
