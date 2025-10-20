package tests;

import POJO.PetStoreUserPojo;
import base_urls.PetStoreBaseUrl;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class C11_PetStore extends PetStoreBaseUrl {

    @Test
    void createPetStoreUserTest() {

        //Prepare the expected data
        PetStoreUserPojo expectedData = new PetStoreUserPojo("67532124", "JohnDoe", "John", "Doe", "johndoes@gmail.com", "John.123", "12345", 0);

        //Send the request
        Response response = given(spec).body(expectedData).post("/v2/user");
        response.prettyPrint();

        //Do assertion
        response
                .then()
                .statusCode(200)
                .body(
                        "code", equalTo(200),
                        "type", equalTo("unknown"),
                        "message", equalTo(expectedData.getId())
                );
    }
}
