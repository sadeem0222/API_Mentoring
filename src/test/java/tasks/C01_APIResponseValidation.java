package tasks;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;


public class C01_APIResponseValidation {


    @Test
    void validateUserResponseHeadersAndStatus() {
        Response response = RestAssured.get("https://fakerestapi.azurewebsites.net/api/v1/Users");



        int actualStatusCode = response.statusCode();
        Assert.assertEquals(200, actualStatusCode, "Status code must be 200");

        String actualContentType = response.contentType();
        Assert.assertTrue(actualContentType.contains("application/json"),
                "Content-Type header must be 'application/json'");

        String actualServerHeader = response.header("Server");


        Assert.assertNotNull(actualServerHeader, "Server header must not be null");
        Assert.assertTrue(actualServerHeader.contains("Kestrel"),
                "Server header must contain 'Kestrel'");

        String actualTransferEncoding = response.header("Transfer-Encoding");
        Assert.assertEquals("chunked", actualTransferEncoding,
                "Transfer-Encoding header must be 'chunked'");


    }
}
