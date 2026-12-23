package selenium_assign;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_linksGreeks {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		ChromeDriver driver =new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.geeksforgeeks.org/");
		Thread.sleep(6000);
		List<WebElement> linkList=driver.findElements(By.xpath("//footer//a"));
		for(WebElement link:linkList)
		{
			System.out.println(link.getText()+" ");
		}
		driver.quit();
	}

}
