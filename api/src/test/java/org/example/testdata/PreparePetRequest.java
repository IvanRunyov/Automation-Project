package org.example.testdata;

import com.github.javafaker.Faker;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import lombok.RequiredArgsConstructor;
import org.example.models.Category;
import org.example.models.PetRequest;
import org.example.models.Tag;
import org.example.models.UserRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PreparePetRequest {

    @Value("${api.pet.base.url}")
    private String baseApiUrl;

    public RequestSpecification getCreatePetRequestSpecification() {
        return RestAssured.given()
                .baseUri(baseApiUrl)
                .contentType(ContentType.JSON)
                .body(prepareRequest());
    }

    public PetRequest prepareRequest() {
        Faker faker = new Faker();

        return PetRequest.builder()
                .id(faker.number().randomDigit())
                .name(faker.name().firstName())
                .category(
                        Category.builder()
                                .id(faker.number().randomDigit())
                                .name("Dogs")
                                .build()
                )
                .photoUrls(List.of("string"))
                .tags(
                        List.of(Tag.builder()
                                        .id(faker.number().randomDigit())
                                        .name(faker.name().firstName())
                                        .build()
                        ))
                .status("available")
                .build();
    }
}