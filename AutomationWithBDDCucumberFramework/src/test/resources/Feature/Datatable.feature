Feature: Testing Contact List App

Scenario: Testing login functionality using Datatable
Given Users on loginpage
When user enter username and passward
| grameshwar230@gmail.com | Ram@2001 |
Then User click on submit button 
And  User verifies the title
Then User click on the add new contact button
Then User enters personal information
        | First Name|Rameshwar               |
		|Last name  |Gaikwad                 |
		|DOB        |12/07/2001              |
		|Email      |grameshwar230@gmail.com |
		|phone      |7972860602              |