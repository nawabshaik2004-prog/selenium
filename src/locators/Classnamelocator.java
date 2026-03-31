package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Classnamelocator {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		
		String Url="https://demo.guru99.com/test/facebook.html";
		driver.get(Url);
		Thread.sleep(2000);
		driver.findElement(By.name("inputtext")).sendKeys("Nawab");
		Thread.sleep(2000);
		driver.findElement(By.name("pass")).sendKeys("Shaikh");
		Thread.sleep(2000);
		driver.findElement(By.id("loginbutton")).click();
		Thread.sleep(2000);
		driver.close();
		
		
	}

}
