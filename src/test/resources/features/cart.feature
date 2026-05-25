
Feature: Shopping Cart Functionality

Scenario: Add product to cart

When User searches product
And User adds product to cart
Then Product should add successfully


Scenario: Update product quantity

When User searches product
And User updates product quantity
Then Updated quantity should display


Scenario: Remove product from cart

When User searches product
And User removes product from cart
Then Cart should become empty


Scenario: Verify total amount

When User searches product
And User adds product to cart
Then Total amount should display


Scenario: Verify empty cart message

When User removes all cart items
Then Empty cart message should display