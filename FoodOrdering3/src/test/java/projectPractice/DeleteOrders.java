package projectPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DeleteOrders {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8081/AppServer/Online_Food_Ordering_System/admin/all_orders.php");
        driver.findElement(By.xpath("//a[@href=\"delete_orders.php?order_del=3\"]")).click();
        driver.switchTo().alert().accept();
	}

}
