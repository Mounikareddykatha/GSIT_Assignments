package selenium_assign;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

/*Launch the HTML page in Chrome.
Locate the iframe using its ID.
Switch to the iframe.
Locate the dropdown using its ID.
Select Green using Selenium's Select class.
*/

public class Daily_frame {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_bf5a5ffc-199b-4418-bd12-3831fe417c43.html");
		Thread.sleep(2000);
		WebElement frame2=driver.findElement(By.tagName("iframe"));
		driver.switchTo().frame(frame2);
		WebElement color=driver.findElement(By.name("color"));
		Thread.sleep(2000);
		Select colordropdown = new Select(color);
		colordropdown.selectByValue("green");
		Thread.sleep(2000);
		driver.quit();
	}

}
