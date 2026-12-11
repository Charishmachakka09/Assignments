package selweeklyassignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_XPath {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
	       Thread.sleep(2000);
	       driver.manage().window().maximize();
	       Thread.sleep(2000);
	       driver.get("https://www.engineerdiaries.com/selenium");
	       Thread.sleep(5000);
	       List<WebElement> headersList=driver.findElements(By.xpath("//th"));
	       for(WebElement header:headersList)
	       {
	    	   System.out.print(header.getText()+" ");
	       }
	       System.out.println();
	       List<WebElement> reportIdList=driver.findElements(By.xpath("//td[contains(@data-testid,'report')]"));
	       for(WebElement reportId:reportIdList)
	       {
	    	   System.out.print(reportId.getText()+" ");
	       }
	       WebElement empRow=driver.findElement(By.xpath("(//tr)[6]"));
	       System.out.println();
	       System.out.println(empRow.getText());
	       List<WebElement> employeeIdList=driver.findElements(By.xpath("//td[contains(@data-testid,'employee')]"));
	       for(WebElement employeeId:employeeIdList)
	       {
	    	   System.out.print(employeeId.getText()+" ");
	       }
	       System.out.println();
	       List<WebElement> departmentList=driver.findElements(By.xpath("//td[contains(@data-testid,'department')]"));
	       for(WebElement department:departmentList)
	       {
	    	   System.out.print(department.getText()+" ");
	       }
	}

}
