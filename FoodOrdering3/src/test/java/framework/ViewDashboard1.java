package framework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import utility.DataFromProperty;

public class ViewDashboard1 {

	public static void main(String[] args) {
		DataFromProperty data= new DataFromProperty();
		String url= data.getProperty("url");
		String username = data.getProperty("username");
		String password = data.getProperty("password");
		String dashBoardUrl = data.getProperty("dashBoardUrl");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.name("submit")).click(); 
        driver.get(dashBoardUrl);
        driver.quit();

	}

}
