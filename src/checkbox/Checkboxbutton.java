package checkbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkboxbutton {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.letskodeit.com/practice");
		Thread.sleep(1000);

		WebElement checkbox1 = driver.findElement(By.id("bmwcheck"));
		checkbox1.click();
		Thread.sleep(1000);

		WebElement checkbox2 = driver.findElement(By.id("benzcheck"));
		checkbox2.click();
		Thread.sleep(1000);

		System.out.println("is selected " + checkbox1.isSelected());
		System.out.println("is selected " + checkbox2.isSelected());
		driver.quit();
	}

}
