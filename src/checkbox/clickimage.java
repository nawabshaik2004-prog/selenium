package checkbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class clickimage {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(1000);
		
		WebElement element=driver.findElement(By.id("user-name"));
		element.sendKeys("standard_user");
		Thread.sleep(1000);
		
		WebElement element1 =driver.findElement(By.id("password"));
		element1.sendKeys("secret_sauce");
		Thread.sleep(1000);
		
		WebElement login=driver.findElement(By.id("login-button"));
		login.click();
		Thread.sleep(1000);
		
		WebElement image=driver.findElement(By.xpath("//img[@data-test=\"inventory-item-sauce-labs-bike-light-img\"]"));
		image.click();
		Thread.sleep(1000);
		
		WebElement cart=driver.findElement(By.id("add-to-cart"));
		cart.click();
		driver.close();
		
		
		
		
		
	}

}
