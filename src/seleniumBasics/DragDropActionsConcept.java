package seleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDropActionsConcept {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", ".\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-1.html");
		driver.manage().window().maximize();
		
		Actions action = new Actions(driver);
		
		//drag and drop concept 
		
		WebElement srcElement = driver.findElement(By.xpath("//div[@id='box1']"));
		action.clickAndHold(srcElement).build().perform();
		
		WebElement trgtElement = driver.findElement(By.xpath("//b[text()='Drop some boxes on me']"));
		action.moveToElement(trgtElement).build().perform();
		
		action.dragAndDrop(srcElement, trgtElement).build().perform();
		
		

	}

}
