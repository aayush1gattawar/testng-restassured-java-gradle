package tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.*;
import utils.ApiHelper;
import utils.TestListener;

/**
 * Comprehensive test class demonstrating ALL TestNG annotations
 * Each annotation is explained with comments for educational purposes
 */
@Listeners(TestListener.class) // @Listeners: Attaches listeners to this test class
public class ApiTestsWithAllAnnotations {
    
    private String baseUrl;
    private int timeout;
    
    /**
     * @BeforeSuite: Runs ONCE before the entire test suite starts
     * Used for: Global setup like database connections, test data preparation
     */
    @BeforeSuite
    public void beforeSuite() {
        System.out.println("@BeforeSuite: Setting up global test environment");
        // Global setup code here
    }
    
    /**
     * @AfterSuite: Runs ONCE after the entire test suite completes
     * Used for: Global cleanup, generating reports, closing connections
     */
    @AfterSuite
    public void afterSuite() {
        System.out.println("@AfterSuite: Cleaning up global test environment");
        // Global cleanup code here
    }
    
    /**
     * @BeforeTest: Runs before each <test> tag in testng.xml
     * Used for: Test-specific setup, loading test configuration
     */
    @BeforeTest
    @Parameters({"baseUrl", "timeout"}) // @Parameters: Injects parameters from testng.xml
    public void beforeTest(@Optional("https://jsonplaceholder.typicode.com") String baseUrl,
                          @Optional("30") String timeout) { // @Optional: Provides default values
        System.out.println("@BeforeTest: Setting up test configuration");
        this.baseUrl = baseUrl;
        this.timeout = Integer.parseInt(timeout);
        System.out.println("Base URL: " + baseUrl + ", Timeout: " + timeout);
    }
    
    /**
     * @AfterTest: Runs after each <test> tag in testng.xml completes
     * Used for: Test-specific cleanup
     */
    @AfterTest
    public void afterTest() {
        System.out.println("@AfterTest: Cleaning up test configuration");
    }
    
    /**
     * @BeforeClass: Runs ONCE before any test method in this class
     * Used for: Class-level setup, initializing shared resources
     */
    @BeforeClass
    public void beforeClass() {
        System.out.println("@BeforeClass: Setting up class-level resources");
    }
    
    /**
     * @AfterClass: Runs ONCE after all test methods in this class complete
     * Used for: Class-level cleanup
     */
    @AfterClass
    public void afterClass() {
        System.out.println("@AfterClass: Cleaning up class-level resources");
    }
    
    /**
     * @BeforeMethod: Runs before EACH test method
     * Used for: Method-level setup, resetting state between tests
     */
    @BeforeMethod
    public void beforeMethod() {
        System.out.println("@BeforeMethod: Preparing for individual test");
    }
    
    /**
     * @AfterMethod: Runs after EACH test method
     * Used for: Method-level cleanup, logging test results
     */
    @AfterMethod
    public void afterMethod() {
        System.out.println("@AfterMethod: Cleaning up after individual test");
    }
    
    /**
     * @BeforeGroups: Runs before any test method belonging to specified groups
     * Used for: Group-specific setup
     */
    @BeforeGroups(groups = {"smoke", "api"})
    public void beforeGroups() {
        System.out.println("@BeforeGroups: Setting up for smoke and api groups");
    }
    
    /**
     * @AfterGroups: Runs after all test methods belonging to specified groups
     * Used for: Group-specific cleanup
     */
    @AfterGroups(groups = {"smoke", "api"})
    public void afterGroups() {
        System.out.println("@AfterGroups: Cleaning up after smoke and api groups");
    }
    
    /**
     * @Test: Marks a method as a test method
     * priority: Controls execution order (lower numbers run first)
     * groups: Categorizes tests for selective execution
     * description: Provides test description for reports
     */
    @Test(priority = 1, groups = {"smoke", "api"}, description = "Verify API returns all posts")
    public void testGetAllPosts() {
        System.out.println("@Test: Executing testGetAllPosts");
        Response response = ApiHelper.getAllPosts();
        
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        Assert.assertTrue(response.jsonPath().getList("$").size() > 0, "Should return posts");
    }
    
    /**
     * @Test with dependsOnMethods: This test depends on another test
     * dependsOnMethods: Ensures this test runs only if dependent test passes
     */
    @Test(priority = 2, groups = {"smoke", "api"}, dependsOnMethods = {"testGetAllPosts"},
          description = "Verify API returns specific post by ID")
    public void testGetPostById() {
        System.out.println("@Test: Executing testGetPostById (depends on testGetAllPosts)");
        Response response = ApiHelper.getPostById(1);
        
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), 1);
    }
    
    /**
     * @Test with invocationCount: Runs the same test multiple times
     * invocationCount: Number of times to execute this test
     */
    @Test(priority = 3, groups = {"regression"}, invocationCount = 2,
          description = "Create post test - runs multiple times")
    public void testCreatePost() {
        System.out.println("@Test: Executing testCreatePost with invocationCount");
        Response response = ApiHelper.createPost("Test Title", "Test Body", 1);
        
        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertNotNull(response.jsonPath().get("id"));
    }
    
    /**
     * @Test with enabled = false: Disables this test
     * enabled: Controls whether test should be executed
     */
    @Test(enabled = false, description = "This test is disabled")
    public void testDisabledTest() {
        System.out.println("This test should not run as it's disabled");
        Assert.fail("This test should not execute");
    }
    
    /**
     * @Test with expectedExceptions: Expects specific exception
     * expectedExceptions: Test passes only if specified exception is thrown
     */
    @Test(groups = {"negative"}, expectedExceptions = AssertionError.class,
          description = "Test that expects an assertion error")
    public void testExpectedException() {
        System.out.println("@Test: Executing test that expects AssertionError");
        Assert.fail("This failure is expected");
    }
}
