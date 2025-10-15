Feature: Dashboard 

Scenario: Adding product to cart
	Given Navigate to Dashboard
	When I click on Add to cart for sauce backpack
	Then Product should be added to cart
	
Scenario Outline: Login functionality with multiple users
	Given user is on the login page
	When user enters "<username>" and "<password>"
	Then user should be logged in 
	
	Examples:
	| username        | password     | message   |
	| standard_user   | secret_sauce | Swag Labs |
	| locked_out_user | secret_sauce | Swag Labs |
	| problem_user    | secret_sauce | Swag Labs |
