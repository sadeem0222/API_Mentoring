package tasks;

import base_urls.PetStoreBaseUrl;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;




public class C02_PetStoreAPI extends PetStoreBaseUrl {
    @Test
    void getPetStoreTest(){
        Response response = given()
                .spec(spec)
                .queryParam("status", "sold")
                .get("/pet/findByStatus");

        response.prettyPrint();

        response.then()
                .statusCode(200)
                .contentType(ContentType.JSON)// 1.Verify that the response array contains at least one item where the status field equals "sold
                .body("status", hasItem("sold"))// 2.Check that the response array contains items with specific pet names (choose any two names that exist in the response)
                .body("name", hasItem("doggie"))// 3. Assert that at least one item in the response array has a name field that contains a specific substring
                .body("name", hasItem(containsString("dog")))// 4.  Confirm that the response array has a specific size (count the number of items in the array)
                .body("id", hasItem(greaterThan(100)))// 5. Verify that at least one item in the response array has an id field with a value greater than a specified number
                .body("status", everyItem(equalTo("sold")))// 6. Check that every item in the response array has a status field with the value "sold"
                .body("name", hasItem(startsWith("d")))// 7.Verify that at least one item in the response array has a name field that starts with a specific prefix
                .body("name", hasItem("doggie"));// 8.Assert that at least one item in the response array has either a specific name or a specific id value
    }
}