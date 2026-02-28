package Stepdefination;

import org.openqa.selenium.edge.EdgeDriver;

public class firstScript {

    public static void main(String[] args) {

        // Configure WebDriver
        System.setProperty("webdriver.edge.driver",
                "C:\\Users\\ADMIN\\mansijava\\Automation\\driverresources\\msedgedriver.exe");
        System.out.println("Configured the WebDriver");

        // Initialize EdgeDriver
        EdgeDriver driver = new EdgeDriver();
        System.out.println("Initialized EdgeDriver");

        // Open/ launch website (example)
        driver.get("https://www.google.com/");
         System.out.println("launch wesite ");
        // Close browser
        driver.close();
    }
}