package com.Webdriver_Casestudies;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class CaseStudy_1 {
	
	Webdriver driver;
	public static void main(String[] args)  {
		driver = new Webdriver();
		driver.get("https://www.selenium.dev/downloads/");
		driver.manage().window().maximize();
		driver.quit();
	}
}


