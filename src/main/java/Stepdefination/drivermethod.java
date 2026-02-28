package Stepdefination;

import org.openqa.selenium.edge.EdgeDriver;

public class drivermethod {
	public static void main(String arg[]) throws InterruptedException {
		launch_fb();//calling the static method
	}

	static void launch_fb() throws InterruptedException  {
		//configure webdriver
		System.setProperty("webdriver.edge" , "C:\\Users\\ADMIN\\mansijava\\Automation\\driverresources\\msedgedriver.exe");
		System.out.println("chromedriver configured");
		
		//linitilize edge driver
		EdgeDriver driver=new EdgeDriver();//importing to them 
		System.out.println("initilize edgr driver");
		driver.get("https://www.facebook.com/");
		System.out.println("facebook launch");
		driver.manage().window().maximize();//full screen
		System.out.println("maximize the screen");
		
		System.out.println("title:"+driver.getTitle());
		System.out.println("currenturl: "+driver.getCurrentUrl());
		driver.navigate().to("https://chatgpt.com/");
		driver.navigate().back();//comes on facebook
		driver.navigate().forward();//go in chatgpt
		Thread.sleep(2000);
		driver.navigate().refresh();
		driver.close();
		System.out.println("driver close");
		
	}
}
