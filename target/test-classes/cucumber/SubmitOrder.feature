@tag
Feature: Purchase the order from Ecommerce website
	I want to use this template for my feature file
	
	Background:
	Given I landed on Ecommerce page
	
	@Regression
	Scenario Outline: Positive Test of submitting the order
		Given Logged in with username <name> and password <password>
		When I add product <productname> to the cart
		And I checkout <productname> and submit the order
		Then "THANKYOU FOR THE ORDER." message is displayed on Confirmation page
		
		Examples:
		|name                     |password     |productname  |
		|anjana.herkal@gmail.com  |Folsom@2021  |ZARA COAT 3  | 
