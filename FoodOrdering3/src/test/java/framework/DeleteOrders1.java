package framework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import utility.DataFromProperty;

public class DeleteOrders1 {

	public static void main(String[] args) {
		DataFromProperty data= new DataFromProperty();
		String url= data.getProperty("url");
		String username = data.getProperty("username");
		String password = data.getProperty("password");
		String orderUrl = data.getProperty("orderUrl");
		String deleteOrderUrl = data.getProperty("deleteOrderUrl");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.name("submit")).click(); 
        driver.get(orderUrl);
        driver.findElement(By.xpath("//a[@href=\"delete_orders.php?order_del=4\"]")).click();
        driver.switchTo().alert().accept();
        driver.quit();

	}

}
