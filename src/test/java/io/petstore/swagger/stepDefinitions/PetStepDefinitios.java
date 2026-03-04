package io.petstore.swagger.stepDefinitions;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.petstore.swagger.questions.common.ResponseServerCode;
import io.petstore.swagger.tasks.pet.PostPetTask;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static io.petstore.swagger.constants.Constants.URL_BASE_PET;
import static org.hamcrest.Matchers.equalTo;


public class PetStepDefinitios {
    private static final String restAPI = URL_BASE_PET;

    @When("I consume the endpoint {string} and i send the user infomation id {string}, nameCategory {string}, namePet {string}")
    public void sendInfoPet(String endpoint, String id, String nameCategory, String namePet) {
        Actor user = Actor.named("user")
            .whoCan(CallAnApi.at(restAPI));

        user.attemptsTo(
                PostPetTask.fromPet(endpoint,id,nameCategory,namePet)
        );

        
    }
    @Then("I can validate the response service {int}")
    public void iCanValidateTheResponseService(Integer code) {
        Actor user = Actor.named("user");

        user.should(
                seeThat(
                        "The response code is", ResponseServerCode.was(), equalTo(code)
                )
        );
    }
}
