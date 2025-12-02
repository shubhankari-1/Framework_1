package projectPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ViewDashboard {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8081/AppServer/Online_Food_Ordering_System/admin/");
		
        driver.findElement(By.name("username")).sendKeys("admin");
        driver.findElement(By.name("password")).sendKeys("codeastro");
        driver.findElement(By.name("submit")).click();
		 
        Thread.sleep(2000);
        driver.get("http://49.249.28.218:8081/AppServer/Online_Food_Ordering_System/admin/dashboard.php");
	}
}
