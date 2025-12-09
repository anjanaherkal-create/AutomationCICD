@tag
Feature: Error Validation
	I want to use this template for my feature file
	
	@ErrorValidation
	Scenario Outline: Negative Test of login
		Given I landed on Ecommerce page
		And Logged in with username <name> and password <password>
		Then "Incorrect email or password." message is displayed
		
		Examples:
		|name                     |password     |
		|anjana.herkal@gmail.com  |Folsom@2     | 
