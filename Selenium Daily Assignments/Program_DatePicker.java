package seldailyassignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_DatePicker {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
	       Thread.sleep(2000);
	       driver.manage().window().maximize();
	       Thread.sleep(2000);
	       driver.get("https://www.oyorooms.com/");
	       Thread.sleep(10000);
	       driver.findElement(By.xpath("//span[@class='c-a7cg6y' and text()='-']")).click();
	       Thread.sleep(3000);
	       WebElement arrow=driver.findElement(By.className("DateRangePicker__PaginationArrowIcon--next"));
	       arrow.click();
	       Thread.sleep(2000);
	       arrow.click();
	       Thread.sleep(2000);
	       arrow.click();
	       Thread.sleep(2000);
	       driver.findElement(By.xpath("//*[text()='10']")).click();
	       Thread.sleep(2000);
	       driver.findElement(By.xpath("//*[text()='12']")).click();
	}

}
