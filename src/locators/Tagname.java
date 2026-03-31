package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Tagname {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver=new FirefoxDriver();
		driver.manage().window().maximize();
		
		String Url="https://www.wikipedia.org/";
		driver.get(Url);
		Thread.sleep(2000);
	
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		System.out.println("Total link on page :"+ links.size());
		
		
		
		for(WebElement link :links) {
		System.out.println(link.getText());
		}
		driver.quit();

}
}