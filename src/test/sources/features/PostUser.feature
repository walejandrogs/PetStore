Feature: Create user

  @PostUser
  Scenario: Create user successfully
    When I consume the endpoint for create user and i send the user infomation id, username, firstName, lastName, email, password, phone
    Then I can validate the response service user
