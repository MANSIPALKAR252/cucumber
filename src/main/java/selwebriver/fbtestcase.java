package selwebriver;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class fbtestcase {
 void invalid_login() {
	 System.setProperty("webdriver.edge.driver", "C:\\\\Users\\\\ADMIN\\\\mansijava\\\\Automation\\\\driverresources\\\\msedgedriver.exe");
	EdgeDriver Driver=new EdgeDriver();
	Driver.get("https://www.facebook.com/");
	Driver.manage().window().maximize();
	//using loactor 
	Driver.findElement(By.id("_R_1h6kqsqppb6amH1_")).sendKeys("manispalkar@gmail.com");
	Driver.findElement(By.id("_R_1hmkqsqppb6amH1_")).sendKeys("12345678");
	Driver.findElement(By.id("_")).click();
 }
 public static void main(String arg[]) {
	 fbtestcase obj=new fbtestcase();
	 obj.invalid_login();
 }
}
