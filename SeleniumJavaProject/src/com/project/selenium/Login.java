package com.project.selenium;
import java.beans.Visibility;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.sql.Time;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TakesScreenshot;

public class Login {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\ChromeDriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://webflow.com/made-in-webflow/mouse-hover");
//		driver.findElement(By.id("username")).sendKeys("student");
//		driver.findElement(By.id("password")).sendKeys("Password123");
//		driver.findElement(By.id("submit")).click();
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//strong[contains(text(),'Congratulations student. You successfully logged i')]")));
//		System.out.println("Logged In Successfully");
//		WebElement element = driver.findElement(By.xpath("//input[@id='female']"));
//		if(!element.isSelected())
//			element.click();
//		else
//			System.out.println("Element already selected");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		WebElement checkelement = driver.findElement(By.xpath("//input[@value='Performance']"));
//		if(!checkelement.isSelected())
//			checkelement.click();
//		else
//			System.out.println("Checkbox element already selected");
//		WebElement sel = driver.findElement(By.xpath("//select[@id='testingDropdown']"));
//		Select s = new Select(sel);
//		s.selectByVisibleText("Manual Testing");
		
//		String Mainwindow = driver.getWindowHandle();
//		driver.findElement(By.xpath("//button[@id='newWindowBtn']")).click();
//		Set <String> Windows = driver.getWindowHandles();
//		for(String handle:Windows)
//		{
//			if(!handle.equals(Mainwindow)) {
//					driver.switchTo().window(handle);
//					driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("veena");
//					driver.findElement(By.xpath("//button[@id='registerbtn']")).click();
//					if(driver.findElement(By.xpath("(//label[normalize-space()='Registration is Successful'])[1]")).isDisplayed()) {
//							System.out.println("Regstration successful!!!");
//							driver.close();
//					}
//					else
//							System.out.println("Failed");
//			}
//								
//		}
//		driver.switchTo().window(Mainwindow);
//		driver.quit();
		
		Actions act = new Actions(driver);
		WebElement ele = driver.findElement(By.xpath("//div[@aria-label='Glowing Cards on Hover-thumbnail']"));
		System.out.println("Element Identified");
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ele);
		act.moveToElement(ele).perform();
		System.out.println("Element hovered");
		act.moveToElement(ele).click();
		//WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		//WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("https://webflow.com/made-in-webflow/website/glow-cards")));
		//WebElement element = driver.findElement(By.linkText("https://webflow.com/made-in-webflow/website/glow-cards"));
		
		//element.click();
		System.out.println("Element clicked");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		File scr = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	    File dest = new File("sshot.png");
	    try {
	    Files.copy(scr.toPath(), dest.toPath());
	    System.out.println("Output file name is: "+dest.getAbsolutePath());
	    }
	    catch (Exception e) {
	    	  System.out.println("Failed to save screenshot: " + e.getMessage());
		}
		driver.close();
	
		 // Take screenshot and store it in a temp file
       // File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Set destination file path
       // File dest = new File("screenshot.png");

//        try {
//            // Copy screenshot from temp to your destination
//            Files.copy(src.toPath(), dest.toPath());
//            System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
//        } catch (IOException e) {
//            System.out.println("Failed to save screenshot: " + e.getMessage());
//        }
        
//    	driver.findElement(By.cssSelector("button[onclick='generateAlertBox()']")).click();
//		Alert alt = driver.switchTo().alert();
//		System.out.println("Alert text"+ alt.getText());
//		alt.accept();
	
		
	}

}
