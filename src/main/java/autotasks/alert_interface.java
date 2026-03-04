package autotasks;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class alert_interface {
	EdgeDriver driver;//declare driver globally
	void launch() {
		driver=new EdgeDriver(); //declaration
		driver.get("https://testautomationpractice.blogspot.com/");//get url of website
		//driver.manage().window().maximize();	
	}
	void simple_alert() {
		driver.findElement(By.id("alertBtn")).click();
		Alert al=driver.switchTo().alert();
		al.accept();//click on ok 
		System.out.println("alert box appear");
		
	}
	void conformation_alert() throws InterruptedException {
		driver.findElement(By.id("confirmBtn")).click();
		Alert al1=driver.switchTo().alert();
		al1.accept();//click ok
		Thread.sleep(3000);
		driver.findElement(By.id("confirmBtn")).click();
		Alert al2=driver.switchTo().alert();
		al2.dismiss();//click clancle
			
	}
	void prompt_alert() throws InterruptedException {
		driver.findElement(By.id("promptBtn")).click();
		Alert al3=driver.switchTo().alert();
		Thread.sleep(3000);
		al3.sendKeys("mansi");
		al3.accept();
	}
	public static void main(String arg[]) throws InterruptedException {
		alert_interface al=new alert_interface();
		al.launch();
		al.simple_alert();
		al.conformation_alert();
	}
}
