package webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Issubmit {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/facebook.html");
		Thread.sleep(2000);

		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("Nawab");
		Thread.sleep(2000);

		WebElement pass = driver.findElement(By.id("pass"));
		pass.sendKeys("1235");
		Thread.sleep(2000);
		driver.findElement(By.id("u_0_b")).submit();
		Thread.sleep(5000);

			driver.close();
	}

}
