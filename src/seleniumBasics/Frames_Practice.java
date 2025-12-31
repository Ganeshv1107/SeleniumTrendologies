package seleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames_Practice {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", ".\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://selenium08.blogspot.com/2019/07/check-box-and-radio-buttons.html");
		driver.manage().window().maximize();
		WebElement textPrint = driver.findElement(By.xpath("//iframe[@id='comment-editor']"));
		driver.switchTo().frame(textPrint);
		WebElement textInFrame = driver.findElement(By.xpath("//p[contains(text(),'To leave a comment')]"));
		String textShown = textInFrame.getText();
		System.out.println("Text shown in frame box is :"      +textShown);
		
		WebElement frameBtn = driver.findElement(By.xpath("//span[text()='Sign in with Google']"));
		frameBtn.click();
		Thread.sleep(2000);
		driver.navigate().back();
		
//		driver.switchTo().defaultContent() --- why this syntax not needed means, if we are clicking any Link in frame and navigate back
		//it will back to entire web  page not in particular frame, thats why 
		
		
		WebElement operaBtn = driver.findElement(By.xpath("//input[@value='Opera']"));
		
		if(operaBtn.isSelected()) {
			System.out.println("already opera Btn is selected");
		}else {
			operaBtn.click();
			System.out.println("no opera button is not selected");
		}
	}

}
