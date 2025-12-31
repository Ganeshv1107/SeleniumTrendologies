package seleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webElementMethodsButtons {
	
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\GANESH V\\eclipse-workspace\\seleniumMarch\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://selenium08.blogspot.com/2019/07/check-box-and-radio-buttons.html");
		driver.manage().window().maximize();
		WebElement red = driver.findElement(By.xpath("//input[@value='red']"));
		red.click();
		if(red.isSelected())
		{
			System.out.println("red check box is selected");
		}else {
			System.out.println("red check box is not selected");
		}
		WebElement blue = driver.findElement(By.xpath("//input[@value='blue']"));
		blue.click();
		if(blue.isSelected())
		{
			System.out.println("blue checkbox is selected");
		}else {
			System.out.println(" blue checkbox is not selected ");
		}
		WebElement orange = driver.findElement(By.xpath("//input[@value='orange']"));
		orange.click();
		Thread.sleep(5000);
		if(orange.isSelected())
		{
			orange.click();
			System.out.println("now orange checkbox unchecked successfully");
		}else {
			System.out.println("orange check box is still checked ");
		}
		driver.findElement(By.xpath("//input[@value='Mozilla']")).click();
		//frame
//		WebElement textPrint = driver.findElement(By.xpath("//iframe[@id='comment-editor']"));
//		driver.switchTo().frame(textPrint);
//		WebElement frameBtn = driver.findElement(By.xpath("//span[text()='Sign in with Google']"));
//		Thread.sleep(4000);
//		frameBtn.click();
//		driver.navigate().back();
//		Thread.sleep(3000);
//		WebElement textInFrame = driver.findElement(By.xpath("//p[contains(text(),'To leave a comment')]"));
//		textInFrame.getText();
//		System.out.println("Text shown in frame box is :"      +textInFrame);
//		driver.switchTo().defaultContent();
		
		
		WebElement operaBtn = driver.findElement(By.xpath("//input[@value='Opera']"));
		
		if(operaBtn.isSelected()) {
			System.out.println("already opera Btn is selected");
		}else {
			operaBtn.click();
			System.out.println("no opera button is not selected");
		}
		
	}
	
		

	
	

}
