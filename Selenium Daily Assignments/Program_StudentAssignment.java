package seldailyassignments;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_StudentAssignment {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
        ChromeDriver driver=new ChromeDriver();
        Thread.sleep(2000);
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("D:\\Selenium\\Selenium Alert Practice.html");
        Thread.sleep(2000);
        
        driver.findElement(By.id("simpleAlert")).click();
        Thread.sleep(5000);
        Alert alertBox=driver.switchTo().alert();
        System.out.println(alertBox.getText());
        alertBox.accept();
        
        driver.findElement(By.name("confirmAlert")).click();
        Thread.sleep(5000);
        Alert confirmBox=driver.switchTo().alert();
        System.out.println(confirmBox.getText());
        confirmBox.dismiss();
        
        driver.findElements(By.tagName("button")).get(2).click();
        Thread.sleep(5000);
        Alert promptBox=driver.switchTo().alert();
        System.out.println(promptBox.getText());
        promptBox.sendKeys("Charishma");
        Thread.sleep(2000);
        promptBox.accept();
        
        WebElement result=driver.findElement(By.id("result"));
        System.out.println(result.getText());
        if(result.getText().contains("Charishma"))
                System.out.println("Verified");
        else
        	System.out.println("Not Verified");
	}

}
