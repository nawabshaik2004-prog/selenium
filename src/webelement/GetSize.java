package webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSize {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.get("https://www.toolsqa.com/selenium-training?q=banner#enroll-form");
		Thread.sleep(2000);
		
		WebElement element=driver.findElement(By.xpath("//button[@class='btn btn-block btn-primary']"));
		System.out.println(" Get size :"+ element.getSize());
		Thread.sleep(1000);
		driver.quit();
		
	}

}
