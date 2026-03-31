package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Idlocators {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new FirefoxDriver();
		driver.get("https://demo.guru99.com/test/facebook.html");
		Thread.sleep(2000);
		driver.findElement(By.id("email")).sendKeys("text");
		Thread.sleep(2000);
		driver.findElement(By.id("pass")).sendKeys("text");
		Thread.sleep(2000);
		driver.findElement(By.id("loginbutton")).click();
		Thread.sleep(2000);
		driver.close();

	}

}
