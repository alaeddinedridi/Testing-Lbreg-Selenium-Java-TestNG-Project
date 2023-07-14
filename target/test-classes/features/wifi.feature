#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template


Feature: Test wifi functionality

	Background: Login the user
			Given browser is open
  		And user is on login page
  		When user enters password
  		And clicks on login
  		Then user is navigated to the favorites page
	
	
	
  Scenario: Configure wifi 2.4Ghz
    When user clicks on wifi tuile
   	And user is navigated to the wifi page
		When user clicks on the wifi band he wants to configure
		Then user is navigated to the wifi band page
 
 	
	Scenario: Configure wifi 5Ghz
    When user clicks on wifi tuile
   	And user is navigated to the wifi page
		When user clicks on the wifi band he wants to configure
		Then user is navigated to the wifi band page