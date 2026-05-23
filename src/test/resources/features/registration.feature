Feature: Registration Functionality

Scenario: Verify navigation to registration page

When User clicks My Account
And User clicks Register link
Then User should navigate to registration page


Scenario: Register user with valid details

When User clicks My Account
And User clicks Register link
And User enters valid registration details
And User clicks Continue button
Then Account should be created successfully


Scenario: Register user with existing email

When User clicks My Account
And User clicks Register link
And User enters existing email
And User clicks Continue button
Then Warning message should display


Scenario: Verify mandatory field validation messages

When User clicks My Account
And User clicks Register link
And User clicks Continue button
Then Mandatory field validation messages should display


Scenario: Verify password mismatch validation

When User clicks My Account
And User clicks Register link
And User enters mismatched passwords
And User clicks Continue button
Then Password mismatch warning should display