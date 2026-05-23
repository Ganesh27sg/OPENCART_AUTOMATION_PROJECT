@logout
Feature: Logout Functionality

Scenario: Verify logout functionality

When User clicks logout option
Then User should logout successfully
Scenario: Verify session termination
When User logout from application
Then User session should terminate

Scenario: Verify navigation to home page after logout
When User logout from application
Then User should navigate to home page
Scenario: Verify session termination

When User clicks logout option
Then  User session should terminate 

Scenario: Verify navigation to home page after logout

When User clicks logout option
Then User should navigate to home page