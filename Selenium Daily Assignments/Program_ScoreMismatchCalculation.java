package seldailyassignments;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_ScoreMismatchCalculation {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
	       Thread.sleep(2000);
	       driver.manage().window().maximize();
	       Thread.sleep(2000);
	       driver.get("https://www.engineerdiaries.com/selenium");
	       Thread.sleep(5000);
	       List<WebElement>tdList=driver.findElements
	    		   (By.xpath("//table//tr"));
	       List<String>nameList=new ArrayList<String>();
	       for(int i=1;i<tdList.size();i++)
	       {
	    	   String name=driver.findElement(By.xpath("//table//tr["+i+"]//td[2]")).getText();
	    	   System.out.print(name+" ");
	    	   WebElement reportId=driver.findElement(By.xpath("//table//tr["+i+"]//td[4]//a"));
	    	   String reportIdValue=reportId.getText();
	    	   reportId.click();
	    	   Thread.sleep(2000);
	    	   int sum=0;
	    	   List<WebElement>tdList2=driver.findElements
	    			   (By.xpath("//table//tr"));
	    	   for(int j=1;j<tdList2.size();j++)
	    	   {
	    		   WebElement scoreElement=driver.findElement(By.xpath("//table//tr["+j+"]//td[3]"));
	    		   String score=scoreElement.getText();
	    		   System.out.print(score+" ");
	    		   sum=sum+Integer.parseInt(score);
	    	   }
	    	   if(sum!=Integer.parseInt(reportIdValue))
	    		   nameList.add(name);
	           Thread.sleep(2000);
	    	   driver.navigate().back();
	    	   System.out.println(reportIdValue);
	       }
	       System.out.println(nameList);
	}

}
