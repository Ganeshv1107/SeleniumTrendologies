package seleniumBasics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseBasedActionsConcept {

	public static void main(String[] args) throws AWTException {
		System.setProperty("webdriver.chrome.driver", ".\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		//Actions concept for click and right click
		
		Actions action = new Actions(driver);
		
		WebElement todayDealElement = driver.findElement(By.xpath("//a[contains(text(),'Today')]"));
		
		action.click(todayDealElement).build().perform();
		
		
		WebElement primeElement = driver.findElement(By.xpath("//span[text()='Prime']"));
		
		action.contextClick(primeElement).build().perform();
		
		
		
		//keyboard based actions concept
		
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		
		
		

	}

}
