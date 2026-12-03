package seldailyassignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Program_ColorSelection {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
        ChromeDriver driver=new ChromeDriver();
        Thread.sleep(2000);
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("file:///D:/Selenium/Iframe%20Dropdown%20Practice.html");
        Thread.sleep(2000);
        WebElement colorFrame=driver.findElement(By.id("colorFrame"));
        driver.switchTo().frame(colorFrame);
        WebElement colorDropdown=driver.findElement(By.id("colorDropdown"));
        Select colorSelect=new Select(colorDropdown);
        colorSelect.selectByValue("green");
	}

}
