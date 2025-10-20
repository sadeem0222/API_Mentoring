package tasks;

import POJO.ActivityPojo;
import base_urls.FakeStoreBaseUrl;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
/*
 Task: Write code that performs all CRUD operations on "activities"
using the Fake REST API at https://fakerestapi.azurewebsites.net
 Requirements:
 1. Use POJO classes for all operations
 2. Implement CREATE (POST) - Add new activity
 3. Implement READ (GET) - Retrieve activity details
 4. Implement UPDATE (PUT) - Modify existing activity
 5. Implement DELETE - Remove activity
 6. Add appropriate assertions for each operation
 */
public class C06_ActivityCRUDTest extends FakeStoreBaseUrl {

    ActivityPojo expectedData;
// 2. Implement CREATE (POST) - Add new activity and assert
    @Test(priority = 1)
    void createtest() {
        expectedData = new ActivityPojo(999, "Learn API Testing", "2025-10-20T00:00:00Z", false);

        Response response = given(spec).body(expectedData).post("/Activities");
        response.prettyPrint();

        response.then()
                .statusCode(anyOf(is(200), is(201)))
                .body("title", equalTo(expectedData.getTitle()),
                        "id", equalTo(expectedData.getId()));
    }
// 3. Implement READ (GET) - Retrieve activity details and assert
    @Test(priority = 2)
    void gettest() {
        Response response = given(spec).get("/Activities/1"); //id=1
        response.prettyPrint();

        response.then()
                .statusCode(200)
                .body("id", equalTo(1),
                        "title", equalTo("Activity 1"));

    }
// 4. Implement UPDATE (PUT) - Modify existing activity and assert
    @Test(priority = 3)
    void updatetest() {
        expectedData = new ActivityPojo(999, "Updated API Testing", "2025-10-21T00:00:00Z", true);

        Response response = given(spec).body(expectedData).put("/Activities/999");
        response.prettyPrint();

        response.then()
                .statusCode(anyOf(is(200), is(204), is(404))); // fake API allows 404
    }
// 5. Implement DELETE - Remove activity and assert
    @Test(priority = 4)
    void deletetest() {
        Response response = given(spec).delete("/Activities/999");
        response.prettyPrint();

        response.then()
                .statusCode(anyOf(is(200), is(204), is(404)));
    }
}
