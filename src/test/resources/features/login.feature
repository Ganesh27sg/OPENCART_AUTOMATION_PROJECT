Feature: Login Functionality

Scenario: Login with valid credentials


When User navigates to login page
And User enters valid email and password
And User clicks login button
Then User should login successfully


Scenario: Login with invalid credentials


When User navigates to login page
And User enters invalid email and password
And User clicks login button
Then User should see warning message


Scenario: Login with blank credentials


When User navigates to login page
And User leaves email and password blank
And User clicks login button
Then User should see validation message


Scenario: Verify login page UI elements


When User navigates to login page
Then User should see all login page elements

Scenario: Login with invalid password

When User navigates to login page
And User enters valid username and invalid password
And User clicks login button
Then User should see invalid password message