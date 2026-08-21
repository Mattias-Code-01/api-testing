package test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.*;

public class CRUDTests {


    @BeforeAll
    public static void setup(){
        RestAssured.baseURI = "http://localhost:3001";
    }

    @Test
    public void testReadHealth(){
        Response response = given().when().get("/ping");

        assertThat(response.statusCode())
                .as( "Status code check")
                .isEqualTo(201);

        assertThat(response.asString())
                .as("Response body check")
                .isEqualTo("Created");
    }

    @Test
    public void testCreateToken(){
        Map<String, String> credentials = new HashMap<>();
        credentials.put("username","admin");
        credentials.put("password","password123");

        Response response = given()
                .contentType(ContentType.JSON)
                .body(credentials)
                .when()
                .post("/auth");

        assertThat(response.statusCode())
                .as("Status code check")
                .isEqualTo(200);

        String token = response.getBody().jsonPath().getString("token");

        assertThat(token)
                .as("Auth token check")
                .isNotBlank();

    }
}
