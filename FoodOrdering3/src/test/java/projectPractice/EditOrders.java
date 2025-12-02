package projectPractice;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class EditOrders {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8081/AppServer/Online_Food_Ordering_System/admin/all_orders.php");
		String parentWindow = driver.getWindowHandle();
		String child = null;
		driver.findElement(By.xpath("//a[@href=\"view_order.php?user_upd=4\"]")).click();
		driver.findElement(By.xpath("(//a[@title=\"Update order\"])[1]")).click();
		Set<String> allWindows = driver.getWindowHandles();
		for (String Win : allWindows) {
			if(!Win.equals(parentWindow)) {
				child=Win;
			}
		}
		driver.switchTo().window(child);
		
		driver.findElement(By.name("username")).sendKeys("Shubhankari");
		driver.findElement(By.name("password")).sendKeys("admin@123");
		driver.findElement(By.name("submit")).click();
		driver.close();
		driver.switchTo().window(parentWindow);
		driver.findElement(By.xpath("(//a[@title=\"Update order\"])[1]")).click();
        WebElement dropdown=driver.findElement(By.name("status"));
        Select select = new Select(dropdown);
        select.selectByVisibleText("Delivered");
        Thread.sleep(2000);
        driver.findElement(By.name("remark")).sendKeys("Order successfully delivered.");
        driver.findElement(By.name("update")).click();
		
	}

}
