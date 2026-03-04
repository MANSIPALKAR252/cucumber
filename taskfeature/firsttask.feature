Feature: facebook login page
Scenario: to verify the user login sucessfully when user enter valid credintials
Given user have account in facebook 
When user enter the valid username 
And user enter the valid password
And click on facebook login button
Then user loging successfully with valid credentials 
 
