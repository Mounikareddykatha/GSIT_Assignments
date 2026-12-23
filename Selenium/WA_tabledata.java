package selenium_assign;
import java.util.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
public class WA_tabledata {
			public static void main(String[] args) throws Exception{
				// TODO Auto-generated method stub
				ChromeDriver driver=new ChromeDriver();
				Thread.sleep(2000);
				driver.manage().window().maximize();
				Thread.sleep(2000);
				driver.get("https://www.engineerdiaries.com/selenium");
				Thread.sleep(5000);
				List<WebElement>headList=
						driver.findElements(By.xpath("//table//th"));
				for(WebElement data:headList)
				{
					System.out.print(data.getText()+" ");
				}
				System.out.println();
				List<WebElement>colList=driver.findElements(By.xpath("//tr//td[4]"));
				for(WebElement data:colList)
				{
					System.out.print(data.getText()+" ");
				}
				System.out.println();
				List<WebElement>row5=driver.findElements(By.xpath("//tr[5]//td"));
				//size=4
				for(int i=0;i<row5.size()-1;i++)
				{
					System.out.print(row5.get(i).getText()+" ");
				}
				List<WebElement>firstcolList=driver.findElements(By.xpath("//tr//td[1]"));
				for(int i=1;i<=firstcolList.size();i++)
				{
					System.out.println(driver.findElement(By.xpath("//tr["+i+"]//td[1]")).getText());
				}
				for(int i=1;i<=5;i++)
				{
					System.out.print(driver.findElement(By.xpath("//tr["+i+"]//td[3]")).getText());
				}
				driver.quit();
			}

		}

	}

}
