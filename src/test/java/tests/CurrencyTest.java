package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class CurrencyTest {

    @DataProvider(name = "currencies")
    public Object[][] currencies() {
        return new Object[][]{
                {"USD", -1, 1},
                {"EUR", -1, 1},
                {"RUB", 1, 100},
        };
    }

    @Test(dataProvider = "currencies")
    public void checkCurrency(String currency, int expectedGrow, int expectedScale) {
        given()
                .baseUri("https://kurs.onliner.by")
                .basePath("/sdapi/kurs/api/bestrate")
                .queryParam("currency", currency)
                .queryParam("type", "nbrb")
        .when()
                .get()
        .then()
                .log().all()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/rate_schema.json"))
                .header("Content-type", containsString("application/json"))
                .body("grow", equalTo(expectedGrow))
                .body("scale", equalTo(expectedScale));
    }
}
