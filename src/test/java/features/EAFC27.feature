Feature: EAFC27

Scenario: Search the EA FC game 

Given the user is in the EA FC index page
When the user clicks the search bar 
And the user enters EA FC in the search bar 
And the user clicks the search button
Then the first game that appears is EA FC
