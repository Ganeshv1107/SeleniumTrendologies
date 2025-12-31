package seleniumBasics;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Alert_Concept {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		System.setProperty("webdriver.chrome.driver", ".\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
		WebElement simple = driver.findElement(By.xpath("//button[contains(text(),'alert box')]"));
		simple.click();
		String simpleText = driver.switchTo().alert().getText();
		System.out.println("Simple Text is :  "   +simpleText);
		driver.switchTo().alert().accept();
		//screenshot 
		TakesScreenshot tsSimple = (TakesScreenshot)driver;
		File src = tsSimple.getScreenshotAs(OutputType.FILE);
		File dest = new File(".\\ScreenShot\\AftersimpleButton.png");
		FileHandler.copy(src, dest);
		
		
		WebElement confirm = driver.findElement(By.xpath("//a[contains(text(),'OK & Cancel')]"));
		confirm.click();
		WebElement confirmBtn = driver.findElement(By.xpath("//button[contains(text(),'confirm box')]"));
		confirmBtn.click();
		//screenshot
//		TakesScreenshot tsConfirm = (TakesScreenshot)driver;
//		File source = tsConfirm.getScreenshotAs(OutputType.FILE);
//		File desti = new File(".\\ScreenShot\\AfterConfirmBox.png");
//		FileHandler.copy(source, desti);
		
		String confirmTxt = driver.switchTo().alert().getText();
		System.out.println("Confirm button Text is : "    +confirmTxt);
		Thread.sleep(1000);
		driver.switchTo().alert().accept();
		//screenshot
		
//		TakesScreenshot tsConfirmAcpt = (TakesScreenshot)driver;
//		File srcAcpt = tsConfirmAcpt.getScreenshotAs(OutputType.FILE);
//		File destAcpt = new File(".\\ScreenShot\\AfterConfirmAcpt.png");
//		FileHandler.copy(srcAcpt, destAcpt);
		
		driver.findElement(By.xpath("//button[contains(text(),'confirm box')]")).click();
		driver.switchTo().alert().dismiss();
		//screenshot
//		TakesScreenshot tsConfirmDisms = (TakesScreenshot)driver;
//		File src3 = tsConfirmDisms.getScreenshotAs(OutputType.FILE);
//		File dest3 = new File(".\\ScreenShot\\AfterConfirmDisms.png");
//		FileHandler.copy(src3, dest3);
		
		driver.findElement(By.xpath("//a[text()='Alert with Textbox '] ")).click();
		WebElement promptBtn = driver.findElement(By.xpath("//button[contains(text(),'prompt box')] "));
		promptBtn.click();
	
		//screenshot
//		TakesScreenshot tsPrompt = (TakesScreenshot)driver;
//		File srcpr = tsPrompt.getScreenshotAs(OutputType.FILE);
//		File destpr = new File(".\\ScreenShot\\AfterpromptBtn.png");
//		FileHandler.copy(srcpr, destpr);
		
		String promptTxt = driver.switchTo().alert().getText();
		System.out.println("prompt Button Text is : "     +promptTxt);
		Thread.sleep(1000);
		driver.switchTo().alert().sendKeys("Ganesh");
		driver.switchTo().alert().accept();
		
		WebElement txtalert = driver.findElement(By.xpath("//p[contains(text(),'Ganesh')]"));
		System.out.println("Text shown in prompt box is : "    +txtalert.getText());
		//screenshot
		
//		TakesScreenshot tsPromptAcpt = (TakesScreenshot)driver;
//		File srcpacpt = tsPromptAcpt.getScreenshotAs(OutputType.FILE);
//		File destpacpt= new File(".\\ScreenShot\\AfterpromptAcpt.png");
//		FileHandler.copy(srcpacpt, destpacpt);
	
		
	}

}
