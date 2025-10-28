
@tag
Feature: Purchase the order form Ecommerce website
		I want to use this template for ny faeture file.
		
Background:
Given I landed on Ecommerce page		
		
@Regression
Scenario Outline: Positive Test of submitting the order.
Given Logged in the username <name> and password <password>
When I add product <productName> to the cart
And checkout <productName> and submit the order
Then "Thankyou for the order." is displayed on confirmation Page
Examples:
|name						|password	|productName|
|sojisjohny98@gmail.com		|Soji@1234	|ZARA COAT 3|
