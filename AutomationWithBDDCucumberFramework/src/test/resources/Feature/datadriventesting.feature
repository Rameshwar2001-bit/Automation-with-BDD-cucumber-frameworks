Feature: Testing Contact List Application

Scenario: Testing validity of Crenditials

Given user click on LoginPage
When user enter providing "<username>" and "<passward>"
Then User clickink on SubmitButton
Then Verifying the title of the page

Examples:
|  username                  | passaward     |
|  grameshwar230@gmail.com   | Ram@2001      |
|  rameshw123@.com           | Ram@2001      |
| grameshwar230@gmail.com    | 233554        |