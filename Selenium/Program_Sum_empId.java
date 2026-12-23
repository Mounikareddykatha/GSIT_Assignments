package selenium_assign;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_Sum_empId {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub

		
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(5000);
		List<String>nameList=new ArrayList<String>();
		List<WebElement>firsttblList=driver.findElements(By.xpath("//table//tr"));
		for(int i=1;i<firsttblList.size();i++)
		{
			String name=driver.findElement(By.xpath("//table//tr["+i+"]//td[2]")).getText();
			System.out.println(name+" ");
			WebElement reportId=driver.findElement(By.xpath("//tr["+i+"]//td[4]/a"));
			String reportIdValue=reportId.getText();
			reportId.click();
			Thread.sleep(2000);
			int sum=0;
			List<WebElement>secondtblList=driver.findElements(By.xpath("//table//tr"));
			for(int j=1;j<secondtblList.size();j++)
			{
				WebElement marksElement=driver.findElement(By.xpath("//table//tr["+j+"]//td[3]"));
				String marks=marksElement.getText();
				sum=sum+Integer.parseInt(marks);
				Thread.sleep(3000);
				
			}
			if(sum!=Integer.parseInt(reportIdValue))
			{
				nameList.add(name);
			}
			sum=0;
			Thread.sleep(3000);
			driver.navigate().back();
			System.out.println(reportIdValue);
			System.out.println(nameList);
			
		}
		
		
	}

}
