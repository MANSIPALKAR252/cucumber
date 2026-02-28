package Stepdefination;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Gemail_login {
@Given("user should create account on gmail")
  public void create_ac() {
	System.out.println("preconadtions:user created the account ");
}
@When("lauch gimal website")
public void login_steps() {
	System.out.println("test steps:user peformed the steps ");
}
@And ("enter emial and password")
public void login_step1() {
	System.out.println("step1:enter the email and passwrod");
}
@And ("click on login button")
public void login_step2() {
	System.out.println("step2:click on login button");
}
@Then("login should be successful")
public void login_button() {
	System.out.println("expected result:login successful ");
}
}
