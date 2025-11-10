package com.det;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownPractice {
	
	public static void main (String [] args) {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\Divyalakshmi\\Downloads\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
		WebElement drp = driver.findElement(By.tagName("select"));
		Select s = new Select(drp);
		
		List<WebElement> allop= s.getOptions();
		for (int i =0; i<allop.size(); i++) {
			System.out.println(allop.get(i).getText());
			
		}
		
		
	}

}
