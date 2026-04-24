package com.flipkart.stepdefinition;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Flipkart {
	static long start;
	static WebDriver driver;
	static String parentWindow;
	@DataProvider(name="mobile")
	public Object[][] mobileName(){
		return new Object[][] {{"realme"}};
	}
	
	@BeforeMethod
	public void startingTime()
	{
		start=System.currentTimeMillis();
		System.out.println("Starting time is :"+start);
	}
	@AfterMethod
	public void endTime()
	{
		long end=System.currentTimeMillis();
		System.out.println("Ending Time is :"+(end-start));
	}
	/*@Test
	public static void browserLaunch() throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	}*/
	@Parameters("url")
	@Test
	public void browserLaunch(String url) throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		Thread.sleep(2000);
	}

	@Test
	public void popup() throws InterruptedException
	{
		driver.findElement(By.xpath("//span[@role='button']")).click();
		Thread.sleep(2000);
	}
	@Test(dataProvider="mobile")
	public void search(String name) throws InterruptedException
	{
		
		driver.findElement(By.xpath("(//input[@name='q'])[1]")).sendKeys(name,Keys.ENTER);
		Thread.sleep(2000);
	}
		@Test
		public void selectOption() throws IOException, InterruptedException
		{
			 parentWindow = driver.getWindowHandle();
			 WebElement seloption = driver.findElement(By.xpath("(//div[@class='RG5Slk'])[1]"));
			String text = seloption.getText();
			System.out.println(text);
			seloption.click();
	Thread.sleep(3000);

		}

	@Test
	public void windowHandle() throws InterruptedException
	{
		
		Set<String> allurl = driver.getWindowHandles();
		System.out.println(allurl);
		for (String window : allurl) {
            if (!parentWindow.equals(window)) {
                driver.switchTo().window(window);
                break;
            }
        }
		Thread.sleep(3000);

        driver.switchTo().window(parentWindow);

	}
	@Test
	public void screenshot() throws IOException
	{
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File des=new File("C:\\Users\\RAJARAJESWARI\\eclipse-workspace\\Testprac\\target\\img.png");
		FileUtils.copyFile(src, des);
	}
}