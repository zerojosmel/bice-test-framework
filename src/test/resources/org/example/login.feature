Feature: Login

  Scenario:  login
    Given Ingreso al portal personas
    When  Ingresamos el usuario '1234567-9' y password '5678'



  Scenario: Successful login
    Given I am on the login page of the website
    When I login with valid credentials
    Then I should be redirected to my account

  Scenario: Incorrect password
    Given I am on the login page of the website
    When I login with a valid email and invalid password
    Then I should see an error message indicating that the password is incorrect