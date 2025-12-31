package seleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Adactin_ChangePwd_Task {
	
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", ".\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/index.php");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("ganeshtrend");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Ganny@143");
		driver.findElement(By.xpath("//input[@class='login_button']")).click();
		driver.findElement(By.xpath("//a[text()='Booked Itinerary']")).click();
		//screenshot
		
		driver.navigate().back();
		driver.findElement(By.xpath("//a[text()='Change Password']")).click();
		driver.navigate().back();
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
		
		
		driver.findElement(By.xpath("//input[@id='Submit']")).click();
		WebElement element = driver.findElement(By.xpath("//input[@id='radiobutton_0']"));
		Thread.sleep(3000);
		
		if(element.isSelected()) {
			System.out.println("Radio button is selected");
		}else {
			element.click();
			System.out.println("Radio button is not selected");
		}
		driver.findElement(By.xpath("//input[@id='continue']")).click();
		driver.findElement(By.xpath("//input[@id='first_name']")).sendKeys("Ganesh");
		driver.findElement(By.xpath("//input[@id='last_name']")).sendKeys("V");
		driver.findElement(By.xpath("//input[@id='cc_num']")).sendKeys("12345678");
		WebElement element2 = driver.findElement(By.xpath("//select[@id='cc_type']"));
		Select creditCardType =  new Select(element2);
		
		creditCardType.selectByValue("MAST");
		
		WebElement expiry = driver.findElement(By.xpath("//select[@id='cc_exp_month']"));
		Select expiryDate = new Select(expiry);
		expiryDate.selectByValue("3");
		
		WebElement expriyYr = driver.findElement(By.xpath("//select[@id='cc_exp_year']"));
		Select expiryYrd = new Select(expriyYr);
		expiryYrd.selectByValue("2024");
		
		driver.findElement(By.xpath("//input[@id='cc_cvv']")).sendKeys("1234");
		driver.findElement(By.xpath("//input[@id='cancel']")).click();
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		
		
//		driver.findElement(By.xpath("//input[@id='Reset']")).click();
		
		
		
	}

}
