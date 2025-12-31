package seleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//Locators - relative X PATH Concept 

public class Locators_Task {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\GANESH V\\eclipse-workspace\\seleniumMarch\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://adactinhotelapp.com/index.php");
		System.out.println("Title is :"   +driver.getTitle());
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("ganeshtrend");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Ganny@143");
		driver.findElement(By.xpath("//input[@class='login_button']")).click();
		//webelement methods
		
		WebElement loginText = driver.findElement(By.xpath("//td[@class='welcome_menu'][1]"));
		String text = loginText.getText();
		System.out.println("Text shown in loginpage is : " +text);
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		
		
		
		
		
		
		
		
	}
	
	

}
