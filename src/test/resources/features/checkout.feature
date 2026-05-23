Feature: Checkout Functionality

Scenario: Verify checkout page access
When User opens checkout page
Then Checkout page should display

Scenario: Enter billing details
When User enters billing details
Then Billing details should save successfully

Scenario: Select shipping method
When User selects shipping method
Then Shipping method should select successfully

Scenario: Select payment method
When User selects payment method
Then Payment method should select successfully

Scenario: Confirm order successfully
When User confirms order
Then Order should place successfully