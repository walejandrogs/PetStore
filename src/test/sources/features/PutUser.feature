Feature: Update User

  @PutUser
  Scenario: Update User successfully
    When I consume the endpoint for update user and i send the user infomation id, username, firstName, lastName, email, password, phone
    Then I can validate the response service user
