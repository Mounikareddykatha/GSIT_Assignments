package selenium_assign;

import org.openqa.selenium.Alert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.*;

public class Daily_alert {

	public static void main(String[] args)throws Exception {
		// TODO Auto-generated method stub

		/*
		 * Student assignment 1. Locate the first button using By.id(), click it,
		 * retrieve the alert text and accept the alert.
		 *  2. Locate the second button
		 * using By.name(), click it, retrieve the alert text and dismiss the alert. 
		 * 3.
		 * Locate the third button using By.tagName(), click it, enter your name in the
		 * prompt box and accept it. 
		 * 4. Verify the result displayed on the webpage.
		 */
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_845984b1-ad93-430a-846d-78099578ebbe.html");
		Thread.sleep(2000);
		driver.findElement(By.id("simpleAlert")).click();
		Thread.sleep(5000);
		Alert alertBox=driver.switchTo().alert();
		System.out.println(alertBox.getText());
		Thread.sleep(5000);
		alertBox.accept();
		
		driver.findElement(By.name("confirmAlert")).click();
		Thread.sleep(5000);
		Alert confirmAlert=driver.switchTo().alert();
		System.out.println(confirmAlert.getText());
		Thread.sleep(5000);
		confirmAlert.dismiss();
		
		List <WebElement> button= driver.findElements(By.tagName("button"));
		button.get(2).click();
		Thread.sleep(5000);
		Alert prompt=driver.switchTo().alert();
		System.out.println(prompt.getText());
		Thread.sleep(5000);
		prompt.sendKeys("Mounika");
		prompt.accept();
		
		Thread.sleep(2000);
		driver.quit();
		
	}

}
