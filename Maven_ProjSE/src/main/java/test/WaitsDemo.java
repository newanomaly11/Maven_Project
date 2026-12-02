package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitsDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver d = new FirefoxDriver();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		d.manage().timeouts().implicitlyWait(Duration.ofMinutes(2));
		
		
		WebDriverWait  w = new WebDriverWait(d, Duration.ofMinutes(2)); //explicit wait
		
		
		
		//Waits are of 3 types:- 
		// 1.Implicit Wait
		// 2. Explicit Wait - Thread.sleep(2000); AND WebDriverWait
		// 3. Fluent Wait
		
		WebElement username = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
		username.sendKeys("Admin");
		//Expectedconditions is predefined class from org.openga.selenium package
		//it will wait until the webelement gets displayed
		
		
		WebElement password = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']")));
		password.sendKeys("admin123");
		
		WebElement loginbtn = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Login')]")));
		loginbtn.click();
		
		WebElement pim = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(.,'PIM')]")));
		pim.click();
		
		WebElement add = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Add')]")));
		add.click();
		Thread.sleep(15000);
		WebElement fname = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='firstName']")));
		fname.sendKeys("Sanaskar");
		
		WebElement mname = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='middleName']")));
		mname.sendKeys("John");
		
		WebElement lname = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='lastName']")));
		lname.sendKeys("Suzuki");
		
		WebElement save = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Save')]")));
		save.click();
		

	}

}
