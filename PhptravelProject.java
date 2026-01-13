package Projects;

import java.io.File;
import java.io.IOException;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PhptravelProject {
public static void main(String[] args) throws InterruptedException, IOException {
	
	System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	driver.get("https://phptravels.com/demo");
	
	WebElement element1 =driver.findElement(By.xpath("//a[contains(@href,'/login')]"));
	element1.click();
	
	String handle1 = driver.getWindowHandle();
	System.out.println(handle1);
	System.out.println(driver.getCurrentUrl());
	System.out.println(driver.getTitle());
	
	Set<String> handles=driver.getWindowHandles();
	System.out.println(handles);
	for(String type:handles) {
		if(!type.equals(element1)) {
			driver.switchTo().window(type);
					}
	}
	System.out.println(driver.getTitle());
	System.out.println(driver.getCurrentUrl());
	
	WebElement elementLogin1 =driver.findElement(By.id("email"));
	elementLogin1.sendKeys("srisubbu33@gmail.com");
	
	WebElement elementLogin2 =driver.findElement(By.name("password"));
	elementLogin2.sendKeys("Sri@98420");
	
	WebElement hide =driver.findElement(By.xpath("//span[text()='visibility']"));
	hide.click();
	
	WebElement checkBox =driver.findElement(By.xpath("//span[contains(text(),'check')]"));
	boolean a =checkBox.isDisplayed();
	System.out.println(a);
	System.out.println(checkBox.isEnabled());
	checkBox.click();
	
	WebElement buttonClick=driver.findElement(By.xpath("//button[@type='submit']"));
	 buttonClick.click();
	 
	 Set<String> dashboardHandles=driver.getWindowHandles();
	 for(String type2:dashboardHandles) {
		 if(!type2.equals(element1)) {
			 driver.switchTo().window(type2);
		 }
	 }
	 System.out.println(driver.getCurrentUrl());
		 
	 WebElement orderClick=driver.findElement(By.xpath("//span[text()='Orders']"));
	 orderClick.click();	 
	 Thread.sleep(5000);
	 
	 WebElement orderCheckbox =driver.findElement(By.xpath("//input[@value='926']"));
	 orderCheckbox.click();
	
	 WebElement orderdelete =driver.findElement(By.xpath("//button[@onclick='bulkDelete()']"));
	 orderdelete.click();
	 
	 Alert accept=driver.switchTo().alert();
	 System.out.println(accept.getText());
	 accept.accept();
	 
	 TakesScreenshot ts =(TakesScreenshot ) driver;
	 File source=ts.getScreenshotAs(OutputType.FILE);
	 File dest=new File("./images.php.png");
	 FileUtils.copyFile(source, dest);
	 System.out.println(driver.getTitle());
	 
	 driver.close();
	 
	 driver.switchTo().window(handle1);
	 System.out.println(driver.getTitle());
	 
	 driver.close();
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
}
