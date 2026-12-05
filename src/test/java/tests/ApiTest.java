package tests;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class ApiTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void getAllPostsReturns100Items() {
        given()
                .when().get("/posts")
                .then().statusCode(200)
                .body("size()", equalTo(100));
    }

    @Test
    public void getSinglePostReturnsCorrectData() {
        given()
                .when().get("/posts/1")
                .then().statusCode(200)
                .body("id", equalTo(1))
                .body("userId", equalTo(1))
                .body("title", notNullValue());
    }

    @Test
    public void createPostReturns201() {
        String payload = "{\"title\":\"foo\",\"body\":\"bar\",\"userId\":1}";

        given()
                .contentType("application/json")
                .body(payload)
                .when().post("/posts")
                .then().statusCode(201)
                .body("title", equalTo("foo"))
                .body("id", notNullValue());
    }

    @Test
    public void nonExistentPostReturns404() {
        given()
                .when().get("/posts/9999")
                .then().statusCode(404);
    }
}