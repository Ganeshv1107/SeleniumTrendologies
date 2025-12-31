package seleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Css_Selector_Concept_Example {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", ".\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		
		WebElement searchElement = driver.findElement(By.cssSelector("input#twotabsearchtextbox"));
		searchElement.sendKeys("Home Appliances");
		
		WebElement searchBox = driver.findElement(By.cssSelector("input[value='Go']"));
		searchBox.click();
		
		driver.navigate().back();
		
		WebElement logoElement = driver.findElement(By.cssSelector("[class^='nav-logo-link']"));
		System.out.println("Logo is :    "  +logoElement.getText());
		
		
		
		

	}

}
