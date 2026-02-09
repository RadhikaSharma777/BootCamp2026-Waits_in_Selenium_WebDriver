package Waits_in_Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import library.Reusability;
import utility.HelperClass;

public class Implicit_Test_Demo {
	public WebDriver driver;
	
	@Test
	public void DemoImplicit() {
		driver = HelperClass.startBrowser("Edge");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.google.com/");
		Reusability.capturedScreenShot(driver, "1. Launch Application - TakesScreenShot");
		
		driver.findElement(By.name("q")).sendKeys("easemytrip" + Keys.ENTER);
		Reusability.capturedScreenShot(driver, "2. Enter Keyword - TakeScreenShot");
	}
}
