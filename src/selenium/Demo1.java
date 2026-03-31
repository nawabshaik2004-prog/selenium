package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.toolsqa.com/selenium-training/");
		String title=driver.getTitle();
		System.out.println(title);
		String currenturl=driver.getCurrentUrl();
		System.out.println(currenturl);
		System.out.println("Page of source :"+ driver.getPageSource());
		Thread.sleep(1000);
		driver.findElement(By.linkText("Go To Registration ")).click();
		Thread.sleep(2000);
		driver.quit();
	
	
	}

}
