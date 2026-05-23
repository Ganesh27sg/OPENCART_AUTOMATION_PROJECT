@search
Feature: Search Product Functionality

Scenario: Search product using valid keyword

When User enters valid product in search box
And User clicks search button
Then Product should display successfully


Scenario: Search product using invalid keyword

When User enters invalid product in search box
And User clicks search button
Then No product message should display


Scenario: Search product with empty field

When User leaves search box empty
And User clicks search button
Then Empty search result should display


Scenario: Verify product details

When User enters valid product in search box
And User clicks search button
Then Product details should display
Scenario: Verify search results

When User enters valid product in search box
And User clicks search button
Then Search results should display