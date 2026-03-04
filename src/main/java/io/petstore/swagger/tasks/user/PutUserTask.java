package io.petstore.swagger.tasks.user;
import io.petstore.swagger.models.user.UserModel;
import io.restassured.http.ContentType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Put;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class PutUserTask implements Task {

    private final String urlComplete;
    private final UserModel userInfo;

    public PutUserTask(String endPoint, UserModel userInfo, String userName ){
        this.urlComplete = endPoint + userName;
        this.userInfo = userInfo;
    }

    @Override
    public <T extends Actor> void performAs(T actor){

        actor.attemptsTo(
                Put.to(urlComplete).with(
                        requestSpecification -> requestSpecification
                                .contentType(ContentType.JSON)
                                .body(userInfo)
                )
        );
    }

    public static PutUserTask fromUser(String endPoint, UserModel userInfo, String userName){
        return instrumented(PutUserTask.class,endPoint,userInfo, userName);
    }

}
