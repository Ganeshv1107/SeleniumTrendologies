package seleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day2_Locators_BasicXpath {
	
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\GANESH V\\eclipse-workspace\\seleniumMarch\\Driver\\chromedriverlatestch.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
		//user name and password need to give 
		WebElement userName = driver.findElement(By.xpath("//input[@name='username']"));
		userName.sendKeys("8220558578");
		
		//password 
		WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
		String attribute = password.getAttribute("name");
		System.out.println("attributeValue:  " +attribute);
		password.sendKeys("Ganny@143");
		
		//login Button
		
		WebElement loginButton = driver.findElement(By.xpath("//div[text() ='Log in']"));
		loginButton.click();
		//gettext
		
		WebElement text = driver.findElement(By.xpath("//span[contains(text() ,'Edit profile')][1]"));
		System.out.println(text.getText()); 	
		
		
		
		
		
		
	
	}

}
