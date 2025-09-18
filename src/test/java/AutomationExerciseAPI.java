

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class AutomationExerciseAPI {

    private static ExtentReports extent;
    private static ExtentTest test;

    @BeforeClass
    public void setup() {
        // Initialize Extent Reports
        ExtentSparkReporter htmlReporter = new ExtentSparkReporter("API_TestReport.html");
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
    }

    @Test(priority = 1)
    public void testGetAllProducts() {
        test = extent.createTest("Get All Products API Test");

        // API Request
        RestAssured.baseURI = "https://automationexercise.com/api/productsList";
        RequestSpecification request = RestAssured.given();
        Response response = request.get();

        // Logging response
        test.info("Response Body: " + response.getBody().asString());

        // Assertions
        Assert.assertEquals(response.getStatusCode(), 200, "Status code mismatch");
        test.pass("Status Code is 200");

        Assert.assertTrue(response.getBody().asString().contains("id"), "Product list is empty");
        test.pass("Product list contains 'id' field");
    }

    @Test(priority = 2)
    public void testPostLoginWithInvalidCredentials() {
        test = extent.createTest("Login API Test with Invalid Credentials");

        // API Request
        RestAssured.baseURI = "https://automationexercise.com/api";
        RequestSpecification request = RestAssured.given();
        request.header("Content-Type", "application/json");

        // JSON Body
        String requestBody = "{ \"email\": \"invalid@test.com\", \"password\": \"wrongpass\" }";
        request.body(requestBody);

        Response response = request.post("/verifyLogin");

        // Logging response
        test.info("Response Body: " + response.getBody().asString());

        // Assertions
        Assert.assertEquals(response.getStatusCode(), 200, "ok 200 Bad Request");
        test.pass("Received 200 ok Request as expected");

        Assert.assertTrue(response.getBody().asString().contains("message"), "Error message missing");
        test.pass("Error message present in response");
    }

    @Test(priority = 3)
    public void testGetAllUsers() {
        test = extent.createTest("Get All Users API Test");

        // API Request
        RestAssured.baseURI = "https://automationexercise.com/api/usersList";
        RequestSpecification request = RestAssured.given();
        Response response = request.get();

        // Logging response
        test.info("Response Body: " + response.getBody().asString());

        // Assertions
        Assert.assertEquals(response.getStatusCode(), 404, "Expected 404 OK response");
        test.pass("Status Code is 404");

        Assert.assertTrue(response.getBody().asString().contains("id"), "User list is empty");
        test.pass("User list contains 'id' field");
    }

    @AfterClass
    public void tearDown() {
        extent.flush(); // Generate the Extent Report
    }
}
