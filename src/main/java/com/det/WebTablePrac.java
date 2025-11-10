package com.det;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class WebTablePrac {
	
	public static void main(String[] args) {
		System.setProperty("webdriver.edge.driver","C:\\Users\\Divyalakshmi\\Downloads\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
		WebElement table =driver.findElement(By.tagName("table"));
		WebElement tbody = table.findElement(By.tagName("tbody"));
		List <WebElement> trows =tbody.findElements(By.tagName("tr"));
		
		for(int i=0; i<trows.size();i++) {
			WebElement rows= trows.get(i);
			List <WebElement> datas=rows.findElements(By.tagName("td"));
			for(int j=0; j<datas.size(); j++) {
				WebElement data = datas.get(j);
				System.out.println(data.getText());
			}
			
			
			
			
			
		}
		
		
		
		
	}

}
