package seleniumBasics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WindowHandlingConcept {

	public static void main(String[] args) throws AWTException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\GANESH V\\eclipse-workspace\\seleniumMarch\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//Parent Window / window 1
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(2000, TimeUnit.MILLISECONDS);
		
		//window 2
		WebElement groceryElmnt = driver.findElement(By.xpath("//span[text()='Grocery']"));
		
		Actions action = new Actions(driver);
		action.contextClick(groceryElmnt).build().perform();
		
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		
		//window 3
		
		WebElement mobilesElmnt = driver.findElement(By.xpath("//span[text()='Mobiles']"));
		action.contextClick(mobilesElmnt).build().perform();
		
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		//window 4
		WebElement appliElmnt = driver.findElement(By.xpath("//span[text()='Appliances']"));
		action.contextClick(appliElmnt).build().perform();
		
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		
		//window 5
		
		WebElement travelElmnt = driver.findElement(By.xpath("//span[text()='Travel']"));
		action.contextClick(travelElmnt).build().perform();
		
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		
		String currentWindowId = driver.getWindowHandle();
		System.out.println("current window id is :  "   + currentWindowId);
		
		Set<String> windowHandles = driver.getWindowHandles();
		
	
		for(String id : windowHandles) {
			if(!id.equals(currentWindowId)  ) {
				driver.switchTo().window(id);
				String title = driver.getTitle();
//				if(!title.contains("Mobile Phones")) {
//					driver.close();
//				}
				System.out.println("current window title is "   +title);
				driver.close();
				
			}
		}
		
		
		
		
		
		
		
		
	}

}
