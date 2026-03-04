package io.petstore.swagger.tasks.user;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class GetUserTask implements Task {

    private final String urlComplete;


    public GetUserTask(String endPoint,String userName ){
        this.urlComplete = endPoint+userName;
    }

    @Override
    public <T extends Actor> void performAs(T actor){
        actor.attemptsTo(
                Get.resource(urlComplete)
        );
    }

    public static GetUserTask withUserName(String endPoint, String userName){
        return instrumented(GetUserTask.class, endPoint,userName);
    }
}
