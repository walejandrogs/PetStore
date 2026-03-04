Feature: Get user

  @GetUser
  Scenario: Get user successfully
    When I consume the endPoint and I look for the userName
    Then I can validate the response service user and userName
