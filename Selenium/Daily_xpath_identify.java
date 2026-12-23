package selenium_assign;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
public class Daily_xpath_identify {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_a3464ada-0e0f-48ba-b245-cb7e0cb2d1b4.html");
		
		
		
		//. reach rahul sharma using text
		driver.findElement(By.xpath("//*[text()='Rahul Sharma']"));
		
		
		//2. reach 79999 using class
		driver.findElement(By.xpath("(//p[@class='price'])[1]"));
		
		
		//3. reach laptop using text and startswith
		driver.findElement(By.xpath("//*[starts-with(text(),'Laptop')]"));
		
		//4. reach java from there go to table tag
		driver.findElement(By.xpath("//*[text()='Java']/ancestor::table"));
		
		
		//5. go to label i agree to terms using text() and contains
		driver.findElement(By.xpath("//label[contains(text(),'I agree to terms')]"));
		

	}

}
