Feature: Product Page Functionality

Scenario: Verify product details

When User searches valid product
And User opens product page
Then Product details should display

Scenario: Verify wishlist button

When User searches valid product
And User opens product page
And User clicks wishlist button
Then Wishlist message should display