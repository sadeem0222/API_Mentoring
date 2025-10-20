package tests;

import base_urls.POSTRequestBaseUrl;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class C10_POSTRequest extends POSTRequestBaseUrl {
    @Test
    void createProductStringTest() {

        //Set the expected data
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("name", "morpheus");
        expectedData.put("job", "leader");
        expectedData.put("id", "496");

        //Send the request
        Response response = given(spec).body(expectedData).post("/api/users");
        response.prettyPrint();

        //Do assertion
        Map actualData = response.as(Map.class);
        assertEquals(response.statusCode(), 201);
        assertEquals(actualData.get("name"), expectedData.get("name"));
        assertEquals(actualData.get("job"), expectedData.get("job"));
        assertEquals(actualData.get("id"), expectedData.get("id"));


    }
}
