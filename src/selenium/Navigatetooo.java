package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigatetooo {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriver driver=new ChromeDriver();
		String Url="https://www.toolsqa.com/selenium-training?q=banner#enroll-form";
		driver.navigate().to(Url);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=’menu-item374′]/a")).click();
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(1000);
		driver.navigate().forward();
		Thread.sleep(1000);
		driver.navigate().to(Url);
		Thread.sleep(1000);
		driver.quit();
		
		}

}
