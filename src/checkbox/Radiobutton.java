package checkbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobutton {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.get("https://www.letskodeit.com/practice");
		Thread.sleep(1000);
		
		WebElement radiobutton1=driver.findElement(By.id("bmwradio"));
		radiobutton1.click();
		Thread.sleep(1000);
		System.out.println("is selected"+ radiobutton1.isSelected());
		driver.quit();
	}
}
