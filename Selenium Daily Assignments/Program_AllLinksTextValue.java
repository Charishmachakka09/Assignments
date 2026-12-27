package seldailyassignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_AllLinksTextValue {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
	       Thread.sleep(2000);
	       driver.manage().window().maximize();
	       Thread.sleep(2000);
	       driver.get("https://www.geeksforgeeks.org/");
	       Thread.sleep(5000);
	       List<WebElement>allLinksText=driver.findElements(By.xpath("//footer//a"));
	       for(WebElement we:allLinksText)
	       {
	    	   System.out.println(we.getText());
	       }
	}

}
