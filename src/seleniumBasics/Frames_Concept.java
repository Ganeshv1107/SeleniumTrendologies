package seleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames_Concept {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", ".\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Frames.html");
		driver.manage().window().maximize();
		WebElement singleFrame = driver.findElement(By.xpath("//iframe[@id='singleframe']"));
		driver.switchTo().frame(singleFrame);
		WebElement textSingle = driver.findElement(By.xpath("//input[@type='text']"));
		Thread.sleep(4000);
		textSingle.sendKeys("single Frame");
		driver.switchTo().defaultContent();
		WebElement nestedFrame = driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']"));
		nestedFrame.click();
		WebElement multiFrame = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
		driver.switchTo().frame(multiFrame);
		WebElement nestedFrameKeys = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
		driver.switchTo().frame(nestedFrameKeys);
		WebElement textMulti = driver.findElement(By.xpath("//input[@type='text']"));
		Thread.sleep(4000);
		textMulti.sendKeys("Nested Frame");
		driver.switchTo().parentFrame();//outer to inner frame varathuku
		driver.switchTo().defaultContent();
		WebElement singleFrameBtn = driver.findElement(By.xpath("//a[text()='Single Iframe ']"));
		singleFrameBtn.click();
		driver.switchTo().frame(singleFrame);
		textSingle.clear();
		Thread.sleep(4000);
	    textSingle.sendKeys(" cleared Single Frame text");
	    
		
		
		
	}

}
