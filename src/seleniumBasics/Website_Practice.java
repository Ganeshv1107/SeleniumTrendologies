package seleniumBasics;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Website_Practice {
	
	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", ".\\Driver\\chromedriverlatestch.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		WebElement tripSelector = driver.findElement(By.xpath("//li[@data-cy='roundTrip']"));
		if(tripSelector.isSelected()) {
			System.out.println("already selected");
		}else {
			System.out.println("now perfectly selected");
			tripSelector.click();
		}
		

}
}
