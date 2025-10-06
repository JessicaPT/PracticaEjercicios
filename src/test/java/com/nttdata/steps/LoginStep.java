package com.nttdata.steps;

import io.restassured.response.Response;

import static net.serenitybdd.rest.SerenityRest.given;
import static net.serenitybdd.rest.SerenityRest.lastResponse;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class LoginStep {
    String URL_BASE = "https://petstore3.swagger.io/api/v3/";

    public void login(String username, String password) {
        Response response = given()
                .baseUri(URL_BASE)
                .queryParam("username", username)
                .queryParam("password", password)
                .log()
                .all()
                .when()
                .get("user/login");

        String message = response.toString();
        System.out.println(message);

    }
    public void validarCodigoRespuesta(int statusCode){
        assertThat(lastResponse().statusCode(),is(statusCode));
    }
}