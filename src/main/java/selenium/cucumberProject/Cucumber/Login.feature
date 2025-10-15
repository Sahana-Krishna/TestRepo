Feature: User Login Functionality

Background:
	Given I am on the login page

Scenario: Successful Login with Valid Credentials
	# Given I am on the login page
	When I enter my username and password
	And I click the login button
	Then I should be navigated to the user dashboard
	
Scenario: Failed Login with inValid Credentials
	# Given I am on the login page
	When I enter my invalid username and password
	And I click the login button
	Then error message should be displayed