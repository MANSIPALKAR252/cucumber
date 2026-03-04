package autotasks;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class select_class {
EdgeDriver driver;
void launch() {
	driver=new EdgeDriver();
	driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
	driver.manage().window().maximize();
	
}
void drop_down() {
	Select sel=new Select(driver.findElement(By.xpath("//*[@id=\"post-2646\"]/div[2]/div/div/div/p/select")));
	sel.selectByValue("AFG");
}
public static void main(String arg[]) {
	select_class s=new select_class();
	s.launch();
	s.drop_down();

	}

}
