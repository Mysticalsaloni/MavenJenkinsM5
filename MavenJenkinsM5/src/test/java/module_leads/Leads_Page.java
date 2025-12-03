package module_leads;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Leads_Page {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
//		Login
		
		driver.get("http://localhost:8888/index.php?action=Login&module=Users");
		
		WebElement username = driver.findElement(By.name("user_name"));
		  username.sendKeys("admin");
		  
		WebElement password = driver.findElement(By.name("user_password"));
		password.sendKeys("manager");
		
		driver.findElement(By.id("submitButton")).click();
		
		 Thread.sleep(1000);
		
//		Create Leads
		
		driver.findElement(By.linkText("Leads"));
		 Thread.sleep(1000);
		 
		driver.findElement(By.cssSelector("img[alt='Create Lead...']")).click();
		 Thread.sleep(1000);
		
		driver.findElement(By.linkText("Contacts")).click();
       
        
//		Filling form
		
		
		
		

	}

}
