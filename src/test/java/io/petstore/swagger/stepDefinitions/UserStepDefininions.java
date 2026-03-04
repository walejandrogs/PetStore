package io.petstore.swagger.stepDefinitions;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.petstore.swagger.models.user.UserModel;
import io.petstore.swagger.questions.common.ResponseServerCode;
import io.petstore.swagger.questions.common.ResponseServerField;
import io.petstore.swagger.tasks.user.GetUserTask;
import io.petstore.swagger.tasks.user.PostUserTask;
import io.petstore.swagger.tasks.user.PutUserTask;
import io.petstore.swagger.utils.UserProvider;

import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static io.petstore.swagger.constants.Constants.URL_BASE_PET;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.stringContainsInOrder;

import io.cucumber.java.Before;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class UserStepDefininions {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    private static final String restAPI = URL_BASE_PET;

    @When("I consume the endpoint for create user and i send the user infomation id, username, firstName, lastName, email, password, phone")
    public void sendInfoUser() {
        String sheet = UserProvider.SHEET_POST;

        OnStage.theActorCalled("User")
                .whoCan(CallAnApi.at(restAPI));

        OnStage.theActorInTheSpotlight().remember("currentSheet", sheet);

        UserModel user = UserProvider.fromExcel(sheet);
        String endPoint = UserProvider.getEndpoint(sheet);

        OnStage.theActorInTheSpotlight().attemptsTo(
                PostUserTask.fromUser(endPoint, user)
        );

    }

    @When("I consume the endPoint and I look for the userName")
    public void sendUserName(){
        String sheet = UserProvider.SHEET_GET;

        OnStage.theActorCalled("user")
                .whoCan(CallAnApi.at(restAPI));

        OnStage.theActorInTheSpotlight().remember("currentSheet", sheet);

        String userName = UserProvider.getUserNameFromExcel(sheet);

        OnStage.theActorInTheSpotlight().remember("userName", userName);

        String endPoint = UserProvider.getEndpoint(sheet);

        OnStage.theActorCalled("user")
                .attemptsTo(
                    GetUserTask.withUserName(endPoint,userName)
                );
    }

    @When("I consume the endpoint for update user and i send the user infomation id, username, firstName, lastName, email, password, phone")
    public void sendInfoUpdateUser() {
        String sheet = UserProvider.SHEET_PUT;

        String endPoint = UserProvider.getEndpoint(sheet);

        UserModel userInfo = UserProvider.fromExcel(sheet);

        String userName = UserProvider.getUserNameFromExcel(sheet);

        OnStage.theActorCalled("User")
                .whoCan(CallAnApi.at(restAPI));

        OnStage.theActorInTheSpotlight().remember("currentSheet", sheet);

        OnStage.theActorInTheSpotlight()
                .attemptsTo(
                        PutUserTask.fromUser(endPoint,userInfo,userName)
                );
    }


    @Then("I can validate the response service user and userName")
    public void iCanValidateTheResponseServiceUser() {
        String sheet = theActorInTheSpotlight().recall("currentSheet");
        int spectedCode = UserProvider.getExpectedStatus(sheet);
        String userName = UserProvider.getUserNameFromExcel(sheet);

        theActorInTheSpotlight().should(
                seeThat(ResponseServerCode.was(), equalTo(spectedCode)),
                seeThat(ResponseServerField.field("username"), equalTo(userName))
        );
    }

    @Then("I can validate the response service user")
    public void iCanValidateTheResponseServiceCode() {

        String sheet = theActorInTheSpotlight().recall("currentSheet");
        int expectedCode = UserProvider.getExpectedStatus(sheet);

        theActorInTheSpotlight().should(
                seeThat(ResponseServerCode.was(), equalTo(expectedCode))
        );
    }


}
