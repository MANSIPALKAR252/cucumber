package autotasks;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class action_class {
EdgeDriver driver;//initilize driver
void launch() {
	driver=new EdgeDriver(); //declaration
	driver.get("https://testautomationpractice.blogspot.com/");//get url of website
	driver.manage().window().maximize();	
}
void mouse_hover() {
	Actions ac=new Actions(driver);
	//ac.moveToElement(driver.findElement(By.xpath("//button[text()='Point Me']"))).build().perform();
	//or bcz of this code is so long
	WebElement ponint=driver.findElement(By.xpath("//button[text()='Point Me']"));
	ac.moveToElement(ponint).build().perform();
	
}
void drag_drop() {
	Actions ac1=new Actions(driver);
	WebElement drag=driver.findElement(By.id("draggable"));
	WebElement drop=driver.findElement(By.id("droppable"));
	ac1.dragAndDrop(drag,drop).build().perform();
	
}
public static void main(String arg[]) {
	 action_class a=new action_class();
	 a.launch();
	 a.mouse_hover();
	 a.drag_drop();
	 
}
}
