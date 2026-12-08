package seldailyassignments;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_MainBrowserWindow {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
        ChromeDriver driver=new ChromeDriver();
        Thread.sleep(2000);
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("D:\\Selenium\\Main Browser Window.html");
        Thread.sleep(5000);
        String parentWin=driver.getWindowHandle();
        if(driver.getTitle().equals("Main Browser Window"))
             System.out.println("Main Browser Window verified");
        driver.findElement(By.id("openWindow")).click();
        Thread.sleep(2000);
        Set<String>windows=driver.getWindowHandles();
        for(String win:windows)
        {
        	if(!win.equals(parentWin))
        		driver.switchTo().window(win);
        }
        if(driver.getTitle().equals("Selenium Assignment"))
            System.out.println("Selenium Assignment verified");
        driver.findElement(By.id("username")).sendKeys("Charishma");
        driver.findElement(By.id("password")).sendKeys("1234");
        Thread.sleep(2000);
        driver.findElement(By.id("submitBtn")).click();
        Thread.sleep(2000);
        WebElement result=driver.findElement(By.id("result"));
        String resultText=result.getText();
        if(resultText.contains("Charishma"))
        	System.out.println("Welcome Message is verified");
        driver.switchTo().window(parentWin);
	}

}
