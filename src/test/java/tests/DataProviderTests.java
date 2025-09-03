package tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.ApiHelper;

/**
 * Test class demonstrating @DataProvider annotation
 * DataProvider supplies test data to test methods
 */
public class DataProviderTests {
    
    /**
     * @DataProvider: Supplies data to test methods
     * name: Identifies the data provider
     * Used for: Data-driven testing, running same test with different inputs
     */
    @DataProvider(name = "postIds")
    public Object[][] getPostIds() {
        // Returns 2D array where each row represents one test execution
        return new Object[][] {
            {1}, // First test execution with postId = 1
            {2}, // Second test execution with postId = 2
            {3}, // Third test execution with postId = 3
            {5}  // Fourth test execution with postId = 5
        };
    }
    
    /**
     * @DataProvider with parallel execution
     * parallel: Enables parallel execution of data-driven tests
     */
    @DataProvider(name = "userPages", parallel = true)
    public Object[][] getUserPages() {
        return new Object[][] {
            {1, "https://reqres.in/api"},
            {2, "https://reqres.in/api"}
        };
    }
    
    /**
     * @DataProvider for negative test scenarios
     */
    @DataProvider(name = "invalidPostIds")
    public Object[][] getInvalidPostIds() {
        return new Object[][] {
            {-1},   // Negative ID
            {0},    // Zero ID
            {9999}  // Non-existent ID
        };
    }
    
    /**
     * Test method using DataProvider
     * dataProvider: Links to the data provider method
     * Each execution gets one row of data from the provider
     */
    @Test(dataProvider = "postIds", groups = {"smoke", "data-driven"},
          description = "Verify posts exist for given IDs")
    public void testGetPostByIdWithDataProvider(int postId) {
        System.out.println("@Test with @DataProvider: Testing post ID " + postId);
        
        Response response = ApiHelper.getPostById(postId);
        
        Assert.assertEquals(response.getStatusCode(), 200, 
            "Status code should be 200 for post ID " + postId);
        Assert.assertEquals(response.jsonPath().getInt("id"), postId,
            "Response should contain correct post ID");
        Assert.assertNotNull(response.jsonPath().getString("title"),
            "Post should have a title");
    }
    
    /**
     * Test method using parallel DataProvider
     */
    @Test(dataProvider = "userPages", groups = {"regression"},
          description = "Verify user pages return valid data")
    public void testGetUsersWithDataProvider(int page, String baseUrl) {
        System.out.println("@Test with parallel @DataProvider: Testing page " + page);
        
        Response response = ApiHelper.getUsers(page);
        
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.jsonPath().getList("data").size() > 0,
            "Page " + page + " should contain user data");
    }
    
    /**
     * Negative test using DataProvider
     */
    @Test(dataProvider = "invalidPostIds", groups = {"negative"},
          description = "Verify invalid post IDs return 404")
    public void testGetInvalidPostIds(int invalidId) {
        System.out.println("@Test negative with @DataProvider: Testing invalid ID " + invalidId);
        
        Response response = ApiHelper.getPostById(invalidId);
        
        // Note: JSONPlaceholder returns 404 for non-existent posts
        if (invalidId <= 0 || invalidId > 100) {
            Assert.assertEquals(response.getStatusCode(), 404,
                "Invalid post ID " + invalidId + " should return 404");
        }
    }
}
