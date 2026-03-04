package io.petstore.swagger.questions.user;
import io.petstore.swagger.models.user.UserModel;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.Actor;

public class BuildUser implements Question<UserModel> {

    private final String  id;
    private final String userName;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String password;
    private final String phone;

    public BuildUser(String id,String userName,String firstName, String lastName,String email, String password, String phone){

        this.id = id;
        this.userName = userName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.phone = phone;
    }

    @Override
    public UserModel answeredBy(Actor actor){
        UserModel userData = UserModel.builder()
                .id(Long.parseLong(id))
                .userName(userName)
                .firstName(firstName)
                .lastName(lastName)
                .email(email)
                .password(password)
                .phone(phone)
                .build();
        return userData;
    }
    public static BuildUser was(String id,String userName,String firstName, String lastName,String email, String password, String phone){
        return  new BuildUser(id,userName,firstName, lastName,email, password, phone);
    }
}
