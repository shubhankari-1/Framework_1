package projectPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddRestaurantCategory {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8081/AppServer/Online_Food_Ordering_System/admin/add_category.php");
		
		driver.findElement(By.name("c_name")).sendKeys("Indian");
		driver.findElement(By.name("submit")).click();
	}

}
