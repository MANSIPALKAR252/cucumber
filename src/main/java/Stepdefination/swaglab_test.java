package Stepdefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class swaglab_test {

    WebDriver driver;   // Correct declaration

    @Given("lauch swaglab website")
    public void lauch_swaglab_website() {

        System.setProperty("webdriver.edge.driver",
                "C:\\Users\\ADMIN\\mansijava\\Automation\\driverresources\\msedgedriver.exe");

        driver = new EdgeDriver();   // initializes

        driver.manage().window().maximize();   // small d
        driver.get("https://www.saucedemo.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @When("enter username as {string} and password {string}")
    public void enter_username_as_standard_user_and_password_secret_sauce(String uname, String pass) {

        driver.findElement(By.id("user-name")).sendKeys(uname);

        driver.findElement(By.id("password")).sendKeys(pass);

        driver.findElement(By.id("login-button")).click();
    }

    @Then("swaglab login should be successful")
    public void swaglab_login_should_be_successful() {
driver.findElement(By.id("login-button")).click();
       
        driver.close();
    }
}