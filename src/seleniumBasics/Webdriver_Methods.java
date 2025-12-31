package seleniumBasics;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Webdriver_Methods {
	
	//webdriver - Interface
	//ChromeDriver - Class

	public static void main(String[] args) {
		//driver setup
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\GANESH V\\eclipse-workspace\\seleniumMarch\\Driver\\chromedriver.exe");
		//webdriver object creation
		WebDriver driver = new ChromeDriver();
		
		//Url Launch
		driver.get("https://www.google.com");
		driver.manage().window().fullscreen();
		String currentUrl = driver.getCurrentUrl();
		System.out.println("Current URL is " +currentUrl);
		String title = driver.getTitle();
		System.out.println("Title  is :"  +title);
		driver.navigate().to("https://www.gmail.com");//URL navigate to gmail
		driver.navigate().back(); //navigate back to google
		driver.navigate().forward(); //again navigate to gmail
		driver.navigate().refresh();
//		driver.switchTo().window(currentUrl);
		driver.close(); //close the current window
		driver.quit();
		
		
		

	}

}
