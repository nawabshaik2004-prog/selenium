package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Partiallinktext {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();

		String Url = "https://www.facebook.com/";
		driver.get(Url);
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("Forgotten")).click();
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(500);
		driver.quit();

	}

}
