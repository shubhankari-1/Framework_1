package framework;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import utility.ExcelUtility;

public class AddRestaurantCategory1 {

	public static void main(String[] args) throws EncryptedDocumentException, FileNotFoundException, IOException {
		ExcelUtility excel1 =  new ExcelUtility();
        String browser = excel1.ToGetDataFromExcel("Sheet1", 5, 0);
        excel1.ToGetDataFromExcel("Sheet1", 5, 1);
       
        WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(browser);
		
		driver.findElement(By.name("c_name")).sendKeys("Indian");
		driver.findElement(By.name("submit")).click();
        driver.quit();

	}

}
