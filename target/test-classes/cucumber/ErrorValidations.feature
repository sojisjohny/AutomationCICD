

@tag
Feature: Error validation
		I want to use this template for ny faeture file.
			
		
@ErrorValidation
Scenario Outline: Negative Test of submitting the order.
Given I landed on Ecommerce page	
When Logged in the username <name> and password <password>
Then "Incorrect email or password." is displayed

Examples:
|name						|password	|
|sojijohny98@gmail.com		|Soji@124	|