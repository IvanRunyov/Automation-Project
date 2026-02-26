package org.example.stepDefinition;

import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.models.UserResponse;
import org.example.testdata.PrepareUserRequest;
import org.springframework.beans.factory.annotation.Value;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@RequiredArgsConstructor
public class UserStepdefs {

    @Value("${api.createUser.path}")
    private String createUserPath;

    private final PrepareUserRequest prepareUserRequest;

    @When("post request is executed via Create User endpoint")
    public void postRequestIsExecutedViaCreateUserEndpoint() {
        UserResponse userResponse = prepareUserRequest.getCreateUserRequestSpecification()
                .when()
                .post(createUserPath)
                .then()
                .log()
                .all()
                .extract()
                .as(UserResponse.class);

        assertThat(userResponse.getFirstName()).isEqualTo("Muhammad");
        assertThat(userResponse.getLastName()).isEqualTo("Ovi");
        assertThat(userResponse.getAge()).isEqualTo(250);

        System.out.println("User created successfully");
    }
}
