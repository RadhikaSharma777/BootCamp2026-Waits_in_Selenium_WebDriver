package Waits_in_Selenium;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;


import utility.HelperClass;

public class Fluent_Wait_Demo {

	public static void main(String[] args) {
	
		WebDriver driver = HelperClass.startBrowser("Chrome");
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-use-explicit-wait-in-selenium.html");
		driver.findElement(By.xpath("//button[text()='Click me to start timer']")).click();
		
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
			       wait.withTimeout(Duration.ofSeconds(30));
			       wait.pollingEvery(Duration.ofSeconds(5));
			       wait.ignoring(NoSuchElementException.class);
	
		WebElement ele = wait.until(new Function<WebDriver, WebElement>() {
			     public WebElement apply(WebDriver ldriver) {
			       WebElement element = ldriver.findElement(By.xpath("//p[@id='demo']"));
			       String eleText = element.getText();
			       
			       if (eleText.equalsIgnoreCase("WebDriver")) {
			    	   System.out.println("text found");
			    	   return element;
			       }
			       else {
			    	   System.out.println("Still waiting - current text is " + eleText);
			    	   return null;
			       }
			     }
		});
		System.out.println("Element display status: " + ele.isDisplayed());
		
	}
}
