package com.det;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class AlertPrac {
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.edge.driver", "C:\\Users\\Divyalakshmi\\Downloads\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://testpages.herokuapp.com/pages/basics/alerts-javascript/");
		
		JavascriptExecutor js =(JavascriptExecutor)driver;
		
		WebElement promptclick = driver.findElement(By.xpath("//button[@onclick=\"show_prompt()\"]"));
		
		js.executeScript("arguments[0].scrollIntoView(false)",promptclick);
		Thread.sleep(2000);
		promptclick.click();
		
		Alert a =driver.switchTo().alert();
		Thread.sleep(2000);
		a.sendKeys("Divya");
		
//		WebElement confirmbox = driver.findElement(By.xpath("//button[@onclick=\"show_confirm()\"]"));
//		
//		confirmbox.click();
//		Alert a =driver.switchTo().alert();
//		
//		a.accept();
		
		
		
	}

}
