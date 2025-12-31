package seleniumBasics;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamicxpath_Practice {
	
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", ".\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		
		WebElement fbLogo = driver.findElement(By.cssSelector("img[alt='Facebook']"));
		System.out.println("logo of fb is:  " +fbLogo);
		
		
		
		driver.findElement(By.xpath("//input[@id='email']//following-sibling::div/div/button")).click();
		
		
	}

}
