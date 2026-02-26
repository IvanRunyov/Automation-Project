package org.example.testdata;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import lombok.RequiredArgsConstructor;
import org.example.models.UserRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PrepareUserRequest {

    @Value("${api.base.url}")
    private String baseApiUrl;

    public RequestSpecification getCreateUserRequestSpecification() {
        return RestAssured.given()
                .baseUri(baseApiUrl)
                .contentType(ContentType.JSON)
                .body(prepareRequest());
    }

    private UserRequest prepareRequest() {
        return UserRequest.builder()
                .firstName("Muhammad")
                .lastName("Ovi")
                .age(250)
                .maidenName("SomeMaidenName")
                .build();
    }
}
