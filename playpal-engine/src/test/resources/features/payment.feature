Feature: Payments

  As a user
  I want to be able to transfer money from my account to another account
  So that I can pay my bills and make purchases

  Scenario: Successful payment
    Given The following accounts exist:
      | Name  | Account Balance |
      | Alice | 5000            |
      | Bob   | 0               |
    When Alice transfers 1000 to Bob
    Then The account balances are:
      | Name  | Account Balance |
      | Alice | 4000            |
      | Bob   | 1000            |

  Scenario: Unsuccessful payment
    Given The following accounts exist:
      | Name  | Account Balance |
      | Alice | 500            |
      | Bob   | 0               |
    When Alice transfers 1000 to Bob
    Then The service call should answer with an error message "Insufficient funds"
    And The account balances are:
      | Name  | Account Balance |
      | Alice | 500            |
      | Bob   | 0            |
