package selday1;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_datepicker {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.oyorooms.com/");
		Thread.sleep(6000);
		driver.findElement(By.xpath("(//span[contains(text(),'-')])[2]")).click();
		Thread.sleep(3000);
		WebElement arrow=driver.findElement(By.className("DateRangePicker__PaginationArrow--next"));
		arrow.click();
		Thread.sleep(3000);
		arrow.click();
		Thread.sleep(3000);
		arrow.click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[text()='10']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[text()='12']")).click();
		driver.quit();
		
	}

}
