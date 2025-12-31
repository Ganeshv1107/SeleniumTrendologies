import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot_Task {

	public static void main(String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\GANESH V\\\\eclipse-workspace\\\\seleniumMarch\\\\Driver\\\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		TakesScreenshot tsGoogle = (TakesScreenshot)driver; // ---> Narrowing //explicit TypeCasting 
		File src = tsGoogle.getScreenshotAs(OutputType.FILE);
		File dest = new File(".\\Screenshot\\GooglePage.jpeg");
		FileHandler.copy(src, dest);
		
		driver.findElement(By.xpath("//span[text() ='Sign in']")).click();
		
		TakesScreenshot tsSignIn = (TakesScreenshot)driver;
		File source = tsSignIn.getScreenshotAs(OutputType.FILE);
		File des = new File(".\\Screenshot\\SignInPage.jpeg");
		FileHandler.copy(source, des);
		
	}
}
