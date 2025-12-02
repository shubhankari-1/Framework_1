package projectPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditUserDetails {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8081/AppServer/Online_Food_Ordering_System/admin/all_users.php");
		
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
        
	}

}
