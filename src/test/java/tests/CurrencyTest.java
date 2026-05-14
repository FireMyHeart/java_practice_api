package tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class CurrencyTest {
    @Test
    public void checkCurrency() {
        given()
                .baseUri("https://kurs.onliner.by")
                .basePath("/sdapi/kurs/api/bestrate")
                .queryParam("currency", "USD")
                .queryParam("type", "nbrb")
        .when()
                .get()
        .then()
                .log().all()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/rate_schema.json"))
                .header("Content-type", containsString("application/json"))
                .body("grow", equalTo(-1))
                .body("scale", equalTo(1));
    }
}
