package seleniumBasics;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JavaScriptExecutor_Concept {

	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver", ".\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		//implicit wait - wait for the whole webpage to load with all webelements present in the page
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		//java script concept using scroll down and up
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		js.executeScript("window.scrollBy(0,2000)", "");
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,-2000)", "");
		Thread.sleep(2000);
		WebElement element = driver.findElement(By.xpath("//a[text()='United Kingdom']"));
		js.executeScript("arguments[0].scrollIntoView()", element);
		
		//Explicit wait - this wait is until the particular webelement available/visible 
		
		WebDriverWait wait = new WebDriverWait(driver, 30);
		wait.until(ExpectedConditions.visibilityOf(element));
		
		
		
		TakesScreenshot tsUklink = (TakesScreenshot)driver;
		File source = tsUklink.getScreenshotAs(OutputType.FILE);
		File des = new File(".\\Screenshot\\UKlinkPage.png");
		FileHandler.copy(source, des);
		
		System.out.println("Before click:"       +driver.getCurrentUrl());
		Thread.sleep(2000);
		js.executeScript("arguments[0].click()", element);
		System.out.println("After click :"       +driver.getCurrentUrl());
		TakesScreenshot tsAccept = (TakesScreenshot)driver;
		File src = tsAccept.getScreenshotAs(OutputType.FILE);
		File desti = new File(".\\Screenshot\\AcceptBtnpage.png");
		FileHandler.copy(src, desti);
		
		
		
		WebElement acceptElmnt = driver.findElement(By.xpath("//input[@name='accept']"));
		js.executeScript("arguments[0].scrollIntoView()", acceptElmnt);
		Thread.sleep(1000);
		js.executeScript("arguments[0].click()", acceptElmnt);
		
		
		WebElement searchBox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		//send keys concept using Javascript - Method 1
		js.executeScript("arguments[0].value='MobilePhones'", searchBox);
		Thread.sleep(2000);
		
		//clar concept using javascript executor
		js.executeScript("arguments[0].value=''", searchBox);
		//send keys concept using JavaScript  - Method 2
		
		js.executeScript("document.getElementById('twotabsearchtextbox').value='laptops'", "");
		TakesScreenshot tsSendKeys = (TakesScreenshot)driver;
		File name = tsSendKeys.getScreenshotAs(OutputType.FILE);
		File nam = new File(".\\Screenshot\\sendkeyspage.png");
		FileHandler.copy(name, nam);
		
		WebElement searchBtn = driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
		js.executeScript("arguments[0].scrollIntoView()", searchBtn);
		js.executeScript("arguments[0].click()", searchBtn);
		
				
				
		

	}

}
