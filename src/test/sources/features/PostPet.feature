Feature: Create pet

    @PostPet
    Scenario Outline: Create pet successfully
        When I consume the endpoint "<endpoint>" and i send the user infomation id "<id>", nameCategory "<nameCategory>", namePet "<namePet>"
        Then I can validate the response service <code>

        Examples:
        |id|nameCategory|namePet|endpoint|code|
        |1  |dog        |doggie |/pet      |200 |