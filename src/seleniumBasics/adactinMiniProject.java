package seleniumBasics;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class adactinMiniProject {

	public static void main(String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver", ".\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/index.php");
		System.out.println("Title is :"   +driver.getTitle());
		WebElement userSearch = driver.findElement(By.xpath("//input[@id='username']"));
		if(userSearch.isDisplayed()) {
			userSearch.sendKeys("ganeshtrend");
			System.out.println("user name box is visible");
		}else {
			System.out.println("user name box is not visible");
		}
		
		WebElement pwdSearch = driver.findElement(By.xpath("//input[@id='password']"));
		
		if(pwdSearch.isDisplayed()) {
			pwdSearch.sendKeys("Ganny@143");
			System.out.println("password search box is visible");
		}else {
			System.out.println("password search box is not visible");
		}
		
		WebElement loginButton = driver.findElement(By.xpath("//input[@class='login_button']"));
		if(loginButton.isEnabled()) {
			loginButton.click();
			System.out.println("Login Button is enabled");
		}else {
			System.out.println("Login button is not enabled ");
		}
		
		WebElement LocationDropDwn = driver.findElement(By.xpath("//select[@id='location']"));
		Select location = new Select(LocationDropDwn);
		location.selectByIndex(6);
		
		WebElement hotelDropdwn = driver.findElement(By.xpath("//select[@id='hotels']"));
		Select hotel = new Select(hotelDropdwn);
		hotel.selectByValue("Hotel Hervey");
		
		
		WebElement roomDropDwn = driver.findElement(By.xpath("//select[@id='room_type']"));
		Select room = new Select(roomDropDwn);
		room.selectByVisibleText("Double");
		
		
		WebElement roomnosDropDwn = driver.findElement(By.xpath("//select[@id='room_nos']"));
		Select roomnos = new Select(roomnosDropDwn);
		roomnos.selectByIndex(2);
		

		
		 //Take Screenshot after login Page
		
		TakesScreenshot tsAfterLogin = (TakesScreenshot)driver;
		File src = tsAfterLogin.getScreenshotAs(OutputType.FILE);
		File dest = new File(".\\ScreenShot\\AfterLogin.png");
		FileHandler.copy(src, dest);
		
		
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		
//		driver.navigate().to("https://demoqa.com/radio-button");
//		List<WebElement> elements = driver.findElements(By.xpath("//input[@type='radio']"));
//		System.out.println(elements);
		
//		WebElement yesRadio = driver.findElement(By.xpath("//input[@id='yesRadio']"));
//		Thread.sleep(8000);
//		yesRadio.click();
//		if(yesRadio.isSelected()) {
//			
//			System.out.println("Yes Radio button is selected");
//			
//		}else {
//			System.out.println("Yes Radio button is not selected ");
//		}
//		
//		driver.close();
//		driver.quit();
		

	}

}
