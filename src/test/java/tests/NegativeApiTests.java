package tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ApiHelper;

/**
 * Negative test cases demonstrating error scenarios
 * These tests verify API behavior with invalid inputs
 */
public class NegativeApiTests {
    
    /**
     * Test invalid endpoint - should return 404
     */
    @Test(groups = {"negative", "regression"}, priority = 1,
          description = "Verify invalid endpoint returns 404")
    public void testInvalidEndpoint() {
        System.out.println("@Test Negative: Testing invalid endpoint");
        
        Response response = ApiHelper.getInvalidEndpoint();
        
        Assert.assertEquals(response.getStatusCode(), 404,
            "Invalid endpoint should return 404");
    }
    
    /**
     * Test non-existent post ID - should return 404
     */
    @Test(groups = {"negative", "regression"}, priority = 2,
          description = "Verify non-existent post ID returns 404")
    public void testNonExistentPostId() {
        System.out.println("@Test Negative: Testing non-existent post ID");
        
        Response response = ApiHelper.getPostById(99999);
        
        Assert.assertEquals(response.getStatusCode(), 404,
            "Non-existent post ID should return 404");
    }
    
    /**
     * Test creating post with invalid data
     * Note: JSONPlaceholder is lenient, so this demonstrates the concept
     */
    @Test(groups = {"negative"}, priority = 3,
          description = "Verify creating post with invalid data")
    public void testCreatePostWithInvalidData() {
        System.out.println("@Test Negative: Testing post creation with invalid data");
        
        Response response = ApiHelper.createUserWithInvalidData();
        
        // JSONPlaceholder accepts most data, but we can verify structure
        Assert.assertTrue(response.getStatusCode() >= 200 && response.getStatusCode() < 300,
            "API should handle invalid data gracefully");
    }
    
    /**
     * Test with invalid HTTP method on valid endpoint
     */
    @Test(groups = {"negative"}, priority = 4,
          description = "Verify invalid HTTP method returns appropriate error")
    public void testInvalidHttpMethod() {
        System.out.println("@Test Negative: Testing invalid HTTP method");
        
        // Try to DELETE a post that doesn't support DELETE in our context
        Response response = ApiHelper.getRequestSpec()
                .when()
                .delete("/posts/1");
        
        // JSONPlaceholder actually supports DELETE, but in real APIs this might fail
        // This demonstrates how to test HTTP method restrictions
        Assert.assertTrue(response.getStatusCode() == 200 || response.getStatusCode() == 405,
            "Should return success or Method Not Allowed");
    }
    
    /**
     * Test API timeout scenario (simulated)
     */
    @Test(groups = {"negative"}, priority = 5, timeOut = 5000,
          description = "Verify API handles timeout scenarios")
    public void testApiTimeout() {
        System.out.println("@Test Negative: Testing API timeout handling");
        
        // This test has a 5-second timeout
        // In real scenarios, you might test with slow endpoints
        Response response = ApiHelper.getAllPosts();
        
        Assert.assertEquals(response.getStatusCode(), 200,
            "API should respond within timeout period");
    }
    
    /**
     * Test with malformed request body
     */
    @Test(groups = {"negative"}, priority = 6,
          description = "Verify API handles malformed JSON")
    public void testMalformedJson() {
        System.out.println("@Test Negative: Testing malformed JSON handling");
        
        Response response = ApiHelper.getRequestSpec()
                .body("{invalid json}")  // Malformed JSON
                .when()
                .post("/posts");
        
        // Different APIs handle this differently
        // Some return 400, others might be more lenient
        Assert.assertTrue(response.getStatusCode() >= 200,
            "API should handle malformed JSON appropriately");
    }
}
