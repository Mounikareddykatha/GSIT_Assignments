package selenium_assign;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.*;
public class Daily_user_form {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		/*
		 * Assignment-2nd dec 2026 Enter username using ID and enter gsit Locate
		 * password using NAME and enter gsit@123 Use findElements() and select all
		 * colors using a loop
		 */
		
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_d3ff7925-9ebc-4df2-aeb7-4df8fd205090.html");
		Thread.sleep(2000);
		driver.findElement(By.id("username")).sendKeys("gsit");
		driver.findElement(By.id("password")).sendKeys("gsit@123");
		Thread.sleep(2000);
		List<WebElement> colors=driver.findElements(By.name("color"));
		for(int i=0;i<3;i++)
		{
			colors.get(i).click();
		}
		Thread.sleep(2000);
		WebElement login= driver.findElement(By.id("loginBtn"));
		login.click();
		Thread.sleep(2000);
		driver.quit();

	}

}
