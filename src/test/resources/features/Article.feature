Feature: User Login Function
This feature is to implement user login functionality

Background: valid Login
Given User is on login page
When User enters credentials
Then User should be on Home page
 
Scenario: Create an Article page
Given User should be on Home Page
When User enter Enter Article details and Publish
Then Article should display on Home page

Scenario: Edit Article
Given User should be on Home Page
When User update an article
Then Updated Article should display on Home page

Scenario: Delete Article
Given User should be on Home Page
When User delete an article
Then Article should not be display on Home page