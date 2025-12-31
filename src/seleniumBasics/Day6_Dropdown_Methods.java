package seleniumBasics;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Day6_Dropdown_Methods {

	public static void main(String[] args) throws IOException {
		 System.setProperty("webdriver.chrome.driver", ".\\Driver\\chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
		 driver.get("http://omayo.blogspot.com/");
		 driver.manage().window().maximize();
		 
		 //single dropdown
		 
		 
		 WebElement singleDropDwn = driver.findElement(By.xpath("//select[@id='drop1']"));
		 Select single = new Select(singleDropDwn);
		 System.out.println("++++ Single Drop down options list is +++++: ");
		 List<WebElement> singleOptions = single.getOptions();
		 for(WebElement e:singleOptions) {
			 String text = e.getText();
			 System.out.println(text);
		 }
		 
		 single.selectByValue("jkl");

		 
		 
		 //multiple dropdown
		 
		 WebElement multipleDropDwn = driver.findElement(By.xpath("//select[@id='multiselect1']"));
		 Select multiple = new Select(multipleDropDwn);
		 System.out.println("+++++Multiple DropDown List is +++++");
		 List<WebElement> Options = multiple.getOptions();
		 for(WebElement m:Options) {
			 String texta = m.getText();
			 System.out.println(texta);
		 }
		 multiple.selectByValue("volvox");
		 multiple.selectByVisibleText("Swift");
		 multiple.selectByIndex(3);
		 multiple.deselectByIndex(1);
		 multiple.selectByIndex(2);
		 
		 System.out.println("=====what i choosen is below==== ");
		 
		 List<WebElement> allSelectedOptions = multiple.getAllSelectedOptions();
		 for(WebElement r:allSelectedOptions) {
			 String textb = r.getText();
			 System.out.println(textb);
		 }
		 
		 
		 if(multiple.isMultiple()) {
			 System.out.println("Yes it selects mulitple options/checkbox");
		 }
		 
		 //after selecting take screenshot method
		 
		 TakesScreenshot dropDown =(TakesScreenshot)driver;
		 File src = dropDown.getScreenshotAs(OutputType.FILE);
		 File dest = new File(".\\Screenhot.png");
		 FileUtils.copyFile(src, dest);
		 
		 multiple.deselectAll();
		 
		 
		 
		 
		 
	}
}
