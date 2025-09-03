package tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ApiHelper;

/**
 * Test class that will be instantiated multiple times using @Factory
 * Each instance tests a different post ID
 */
public class FactoryTests {
    
    private int postId;
    private String expectedTitle;
    
    /**
     * Constructor for Factory instantiation
     * @Factory creates multiple instances of this class with different parameters
     */
    public FactoryTests(int postId, String expectedTitle) {
        this.postId = postId;
        this.expectedTitle = expectedTitle;
        System.out.println("Factory instance created for post ID: " + postId);
    }
    
    /**
     * Test method that runs for each Factory instance
     * Each instance tests a different post ID
     */
    @Test(groups = {"factory", "regression"}, 
          description = "Verify post data using Factory pattern")
    public void testPostData() {
        System.out.println("@Test in Factory instance: Testing post ID " + postId);
        
        Response response = ApiHelper.getPostById(postId);
        
        Assert.assertEquals(response.getStatusCode(), 200,
            "Status code should be 200 for post " + postId);
        Assert.assertEquals(response.jsonPath().getInt("id"), postId,
            "Response should contain correct post ID");
        
        // Verify title contains expected text (partial match for demo)
        String actualTitle = response.jsonPath().getString("title");
        Assert.assertNotNull(actualTitle, "Post should have a title");
        
        if (expectedTitle != null && !expectedTitle.isEmpty()) {
            Assert.assertTrue(actualTitle.toLowerCase().contains(expectedTitle.toLowerCase()),
                "Title should contain expected text: " + expectedTitle);
        }
    }
    
    /**
     * Additional test method in Factory class
     * Demonstrates that all test methods run for each Factory instance
     */
    @Test(groups = {"factory"}, dependsOnMethods = {"testPostData"},
          description = "Verify post has required fields")
    public void testPostStructure() {
        System.out.println("@Test structure check for post ID: " + postId);
        
        Response response = ApiHelper.getPostById(postId);
        
        // Verify required fields exist
        Assert.assertNotNull(response.jsonPath().get("id"), "Post should have ID");
        Assert.assertNotNull(response.jsonPath().get("title"), "Post should have title");
        Assert.assertNotNull(response.jsonPath().get("body"), "Post should have body");
        Assert.assertNotNull(response.jsonPath().get("userId"), "Post should have userId");
    }
}
