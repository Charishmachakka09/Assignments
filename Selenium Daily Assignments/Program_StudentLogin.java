package seldailyassignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_StudentLogin {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
        ChromeDriver driver=new ChromeDriver();
        Thread.sleep(2000);
        driver.get("file:///D:/Selenium/Simple%20Selenium%20Locator%20Practice.html");
        Thread.sleep(5000);
        driver.manage().window().maximize();
        Thread.sleep(2000);
        WebElement username=driver.findElement(By.id("username"));
        username.sendKeys("gsit");
        WebElement password=driver.findElement(By.id("password"));
        password.sendKeys("gsit@123");
        List<WebElement>colorList=driver.findElements(By.name("color"));
        for(WebElement we:colorList)
        {
        	we.click();
        }        
	}

}
