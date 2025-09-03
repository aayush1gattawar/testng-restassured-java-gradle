package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * Utility class for common API operations using RestAssured
 * Provides reusable methods for HTTP operations
 */
public class ApiHelper {
    
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";
    private static final String REQRES_BASE_URL = "https://reqres.in/api";
    
    static {
        // Configure RestAssured defaults
        RestAssured.baseURI = BASE_URL;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
    
    /**
     * Get request specification with common headers
     */
    public static RequestSpecification getRequestSpec() {
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json");
    }
    
    /**
     * Get all posts from JSONPlaceholder API
     */
    public static Response getAllPosts() {
        return getRequestSpec()
                .when()
                .get("/posts");
    }
    
    /**
     * Get specific post by ID
     */
    public static Response getPostById(int postId) {
        return getRequestSpec()
                .pathParam("id", postId)
                .when()
                .get("/posts/{id}");
    }
    
    /**
     * Create a new post
     */
    public static Response createPost(String title, String body, int userId) {
        String requestBody = String.format(
            "{\"title\": \"%s\", \"body\": \"%s\", \"userId\": %d}",
            title, body, userId
        );
        
        return getRequestSpec()
                .body(requestBody)
                .when()
                .post("/posts");
    }
    
    /**
     * Get users from Reqres API
     */
    public static Response getUsers(int page) {
        return RestAssured.given()
                .baseUri(REQRES_BASE_URL)
                .queryParam("page", page)
                .when()
                .get("/users");
    }
    
    /**
     * Get invalid endpoint for negative testing
     */
    public static Response getInvalidEndpoint() {
        return getRequestSpec()
                .when()
                .get("/invalid-endpoint");
    }
    
    /**
     * Create user with invalid data for negative testing
     */
    public static Response createUserWithInvalidData() {
        return getRequestSpec()
                .body("{\"invalid\": \"data\"}")
                .when()
                .post("/users");
    }
}
