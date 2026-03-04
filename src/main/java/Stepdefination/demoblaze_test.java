package Stepdefination;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class demoblaze_test {
	EdgeDriver driver;
@Given("demoblaze website should be lauch")	
public void demoblazeapplication() {
     driver = new EdgeDriver();
}

@When("click on samnung phone ")
public void dblaze_steps(String uemail,String pass) {

	 
	
}
@And("click on add to cart button")
public void click_cartbtn() {
	
	
}
@And("handled the alert message")
public void alartmsg() {
	
	
}

@Then("validate the outcome of demoblaze add to cart button")
public void result_demoblaze() {
	
}
}

