package test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

public class CRUDTests {

    private static final String BASE_URL = "http://localhost:3001";

    @Test
    public void testReadHealth(){
        Response response = RestAssured.given().when().get(BASE_URL + "/ping");

        assertThat(response.statusCode())
                .isEqualTo(201)
                .describedAs( "Status code check");

        assertThat(response.getBody().asString())
                .isEqualTo("Created")
                .describedAs("Response body check");
    }
}
