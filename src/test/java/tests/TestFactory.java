package tests;

import org.testng.annotations.Factory;

/**
 * Factory class demonstrating @Factory annotation
 * Creates multiple instances of test classes with different parameters
 */
public class TestFactory {
    
    /**
     * @Factory: Creates multiple instances of test classes
     * Used for: Running same test logic with different configurations/data
     * Returns array of test class instances
     */
    @Factory
    public Object[] createInstances() {
        System.out.println("@Factory: Creating multiple test instances");
        
        // Create multiple instances of FactoryTests with different parameters
        return new Object[] {
            new FactoryTests(1, "sunt"),     // Test post 1, expect title to contain "sunt"
            new FactoryTests(2, "qui"),      // Test post 2, expect title to contain "qui"
            new FactoryTests(3, "ea"),       // Test post 3, expect title to contain "ea"
            new FactoryTests(4, "eum"),      // Test post 4, expect title to contain "eum"
            new FactoryTests(5, "nesciunt")  // Test post 5, expect title to contain "nesciunt"
        };
    }
    
    /**
     * Alternative Factory method demonstrating different instantiation
     * This creates instances for different API endpoints
     */
    @Factory
    public Object[] createApiTestInstances() {
        System.out.println("@Factory: Creating API test instances");
        
        // You can create instances of different test classes too
        return new Object[] {
            new FactoryTests(10, null),  // Test without title expectation
            new FactoryTests(15, null),
            new FactoryTests(20, null)
        };
    }
}
