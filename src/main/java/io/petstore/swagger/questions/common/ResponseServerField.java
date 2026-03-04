package io.petstore.swagger.questions.common;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ResponseServerField implements Question<String> {
    private final String field;

    public ResponseServerField(String field){
        this.field = field;
    }

    @Override
    public String answeredBy(Actor actor){
        return SerenityRest.lastResponse().jsonPath().getString(field);
    }

    public static ResponseServerField field(String field){
        return new ResponseServerField(field);
    }
}
