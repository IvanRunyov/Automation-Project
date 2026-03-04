package org.example.stepDefinition;

import context.ContextKeys;
import context.ScenarioContext;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

import io.restassured.specification.RequestSpecification;
import org.assertj.core.api.Assertions;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.models.PetRequest;
import org.example.testdata.PreparePetRequest;
import org.example.testdata.PrepareUserRequest;
import org.springframework.beans.factory.annotation.Value;

@RequiredArgsConstructor
public class PetStoreDefs {

    @Value("${api.createPet.path}")
    private String createPetPath;

    private final PreparePetRequest preparePetRequest;
    private final ScenarioContext scenarioContext;

    @When("post request is executed via Create Pet endpoint")
    public void postRequestIsExecutedViaCreatePetEndpoint() {

        PetRequest createPetRequestExpected = preparePetRequest.prepareRequest();

        scenarioContext.set(ContextKeys.PET_REQUEST, createPetRequestExpected);

        PetRequest petRequest = preparePetRequest.getCreatePetRequestSpecification()
                .when()
                .post(createPetPath)
                .then()
                .statusCode(anyOf(is(200), is(201)))
                .log()
                .all()
                .extract()
                .as(PetRequest.class);

        scenarioContext.set(ContextKeys.PET_RESPONSE, petRequest);
    }

    @Then("the created pet is valid")
    public void theCreatedPetIsValid() {
        PetRequest petRequestExpected = scenarioContext.get(ContextKeys.PET_REQUEST, PetRequest.class);

        PetRequest petResponseActual = scenarioContext.get(ContextKeys.PET_RESPONSE, PetRequest.class);

        Assertions.assertThat(petResponseActual)
                .usingRecursiveComparison()
                .comparingOnlyFields("id", "name")
                .isEqualTo(petRequestExpected);

        System.out.println("Pet created successfully");

    }
}
