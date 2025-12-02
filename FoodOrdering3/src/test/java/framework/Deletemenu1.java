package framework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import utility.DataFromProperty;

public class Deletemenu1 {

	public static void main(String[] args) {
		
		//load property file
		DataFromProperty data= new DataFromProperty();
		String url= data.getProperty("url");
		String username = data.getProperty("username");
		String password = data.getProperty("password");
		String menuUrl = data.getProperty("menuUrl");
		String deleteMenuUrl = data.getProperty("deleteMenuUrl");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		
		driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.name("submit")).click(); 
        driver.get(menuUrl);	
        driver.findElement(By.xpath("//a[@href=\"delete_menu.php?menu_del=12\"]")).click();
        driver.quit();
		

	}

}
