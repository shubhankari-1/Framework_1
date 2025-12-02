package framework;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import utility.ExcelUtility;

public class EditMenu1 {

	public static void main(String[] args) throws EncryptedDocumentException, FileNotFoundException, IOException {
		ExcelUtility excel1 = new ExcelUtility();
        String browser = excel1.ToGetDataFromExcel("Sheet1",1,0);
        excel1.ToGetDataFromExcel("Sheet1", 1, 1);
        excel1.ToGetDataFromExcel("Sheet1", 1, 2);
        excel1.ToGetDataFromExcel("Sheet1", 1, 3);
        excel1.ToGetDataFromExcel("Sheet1", 1, 4);
        excel1.ToGetDataFromExcel("Sheet1", 1, 5);
        
        
        WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(browser);
        driver.findElement(By.xpath("//a[@href=\"update_menu.php?menu_upd=13\"]")).click();
        
        WebElement dishName = driver.findElement(By.name("d_name"));
        dishName.clear();
        dishName.sendKeys("Chicken wings");
        
        WebElement about = driver.findElement(By.name("about"));
        about.clear();
        about.sendKeys("Fried chicken wings tossed in spicy Buffalo sauce");
        
        WebElement price = driver.findElement(By.name("price"));
        price.clear();
        price.sendKeys("15.00");
        
        WebElement image = driver.findElement(By.name("file"));
        image.sendKeys("C:\\Users\\Shubhankari Dash\\Downloads\\9.jpg");
        
        Select dropdown =  new Select(driver.findElement(By.name("res_name")));
        dropdown.selectByVisibleText("Eataly");
        
        driver.findElement(By.name("submit")).click();
        driver.quit();
	}

}
