package framework;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import utility.ExcelUtility;

public class EditUsers1 {

	public static void main(String[] args) throws EncryptedDocumentException, FileNotFoundException, IOException {
		ExcelUtility excel1 =  new ExcelUtility();
        String browser = excel1.ToGetDataFromExcel("Sheet1", 3, 0);
        excel1.ToGetDataFromExcel("Sheet1", 3, 1);
        excel1.ToGetDataFromExcel("Sheet1", 3, 2);
        excel1.ToGetDataFromExcel("Sheet1", 3, 3);
        excel1.ToGetDataFromExcel("Sheet1", 3, 4);
        excel1.ToGetDataFromExcel("Sheet1", 3, 5);
        
        WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(browser);
		
		driver.findElement(By.xpath("//a[@href=\"update_users.php?user_upd=16\"]")).click();
		WebElement name =driver.findElement(By.name("uname"));
		name.clear();
		name.sendKeys("Shubhankari");
		WebElement firstname=driver.findElement(By.name("fname"));
		firstname.clear();
		firstname.sendKeys("Shubhankari");
		WebElement lastname=driver.findElement(By.name("lname"));
		lastname.clear();
		lastname.sendKeys("Dash");
		WebElement email=driver.findElement(By.name("email"));
		email.clear();
		email.sendKeys("shubha123@gmail.com");
		WebElement password=driver.findElement(By.name("password"));
		password.clear();
		password.sendKeys("Shubha@123");
		WebElement phone=driver.findElement(By.name("phone"));
		phone.clear();
		phone.sendKeys("7862346510");
		driver.findElement(By.name("submit")).click();
		driver.quit();
        
        
	}

}
