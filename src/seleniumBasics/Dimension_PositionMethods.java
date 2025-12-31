package seleniumBasics;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dimension_PositionMethods {

	
	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\GANESH V\\eclipse-workspace\\seleniumMarch\\Driver\\chromedriver.exe");
		//webdriver object creation
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.navigate().to("https://www.instagram.com/");
		//dimension and position settings
		Dimension dimension = new Dimension(500, 500);
		driver.manage().window().setSize(dimension);
		System.out.println(driver.manage().window().getSize());
		
		
		Point point = new Point(250, 250);
		driver.manage().window().setPosition(point);
		System.out.println(driver.manage().window().getPosition());
		
		
		
		
	}
}
