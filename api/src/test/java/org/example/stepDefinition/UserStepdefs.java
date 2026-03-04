package org.example.stepDefinition;

import context.ContextKeys;
import context.ScenarioContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.models.UserResponse;
import org.example.testdata.PrepareUserRequest;
import org.springframework.beans.factory.annotation.Value;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

@RequiredArgsConstructor
public class UserStepdefs {

    @Value("${api.createUser.path}")
    private String createUserPath;

    private final PrepareUserRequest prepareUserRequest;
    private final ScenarioContext scenarioContext;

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

        scenarioContext.set(ContextKeys.USER_RESPONSE, userResponse);
        scenarioContext.set("someKey", "someValue");

        System.out.println("User created successfully");
    }

    @Then("the created user is valid")
    public void theCreatedUserIsValid() {
        UserResponse userResponse = scenarioContext.get(ContextKeys.USER_RESPONSE, UserResponse.class);

//        assertAll(
//                () -> assertThat(userResponse.getFirstName()).isEqualTo("Muhammads"),
//                () -> assertThat(userResponse.getMaidenName()).isEqualTo("SomeMaidenName"),
//                () -> assertThat(userResponse.getAge()).isEqualTo(20)
//        );

        assertSoftly(softly -> {
            softly.assertThat(userResponse.getFirstName()).isEqualTo("Muhammads");
            softly.assertThat(userResponse.getMaidenName()).isEqualTo("SomeMaidenName");
            softly.assertThat(userResponse.getAge()).isEqualTo(20);
        });
    }
}
