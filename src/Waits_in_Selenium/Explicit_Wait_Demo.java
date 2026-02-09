package Waits_in_Selenium;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import library.Reusability;
import utility.HelperClass;

public class Explicit_Wait_Demo {
	public WebDriver driver;
	
	@Test
	public void DemoImplicit() {
		driver = HelperClass.startBrowser("Chrome");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.easycalculation.com/");
		Reusability.capturedScreenShot(driver, "1. Launch Application - TakesScreenShot");
		
		driver.findElement(By.name("q")).sendKeys("easemytrip" + Keys.ENTER);
		Reusability.capturedScreenShot(driver, "2. Enter Keyword - TakeScreenShot");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement mylink = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#']")));
		
		mylink.click();
		Reusability.capturedScreenShot(driver, "3. Launch Application - TakesScreenShot");
		
		driver.quit();
	}
}
