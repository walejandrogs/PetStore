package io.petstore.swagger.tasks.user;
import io.petstore.swagger.models.user.UserModel;
import io.restassured.http.ContentType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class PostUserTask implements Task {
    private final String endPoint;
    private final UserModel userInfo;

    public PostUserTask(String endPoint, UserModel userInfo ){
        this.endPoint = endPoint;
        this.userInfo = userInfo;
    }

    @Override
    public <T extends Actor> void performAs(T actor){

        actor.attemptsTo(
                Post.to(endPoint).with(
                        requestSpecification -> requestSpecification
                                .contentType(ContentType.JSON)
                                .body(userInfo)
                )
        );

    }
    public static PostUserTask fromUser(String endPoint, UserModel userInfo){
        return instrumented(PostUserTask.class,endPoint,userInfo);
    }


}
