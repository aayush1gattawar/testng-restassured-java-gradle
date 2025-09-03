# TestNG RestAssured Java Gradle Framework

A comprehensive test automation framework demonstrating **all TestNG annotations** with RestAssured for API testing.

## Framework Structure

```
src/
└── test/
    ├── java/
    │   ├── tests/
    │   │   ├── ApiTestsWithAllAnnotations.java  # All TestNG annotations demo
    │   │   ├── DataProviderTests.java           # @DataProvider examples
    │   │   ├── FactoryTests.java                # @Factory test class
    │   │   ├── TestFactory.java                 # @Factory implementation
    │   │   └── NegativeApiTests.java            # Negative test scenarios
    │   └── utils/
    │       ├── ApiHelper.java                   # API utility methods
    │       └── TestListener.java                # @Listeners implementation
    └── resources/
        ├── testng.xml                           # TestNG suite configuration
        └── logback-test.xml                     # Logging configuration
```

## Dependencies (Latest Versions)

- **TestNG**: 7.8.0
- **RestAssured**: 5.3.2
- **Jackson**: 2.15.2
- **Logback**: 1.4.11

## TestNG Annotations Demonstrated

### Suite/Test Level
- `@BeforeSuite` / `@AfterSuite` - Global setup/cleanup
- `@BeforeTest` / `@AfterTest` - Test tag setup/cleanup
- `@Parameters` / `@Optional` - Parameter injection from testng.xml

### Class Level
- `@BeforeClass` / `@AfterClass` - Class-level setup/cleanup
- `@Listeners` - Attach listeners to test classes

### Method Level
- `@BeforeMethod` / `@AfterMethod` - Method-level setup/cleanup
- `@Test` - Test method with various attributes:
  - `priority` - Execution order
  - `groups` - Test categorization
  - `dependsOnMethods` - Test dependencies
  - `enabled/disabled` - Enable/disable tests
  - `invocationCount` - Multiple executions
  - `expectedExceptions` - Expected exception testing
  - `timeOut` - Test timeout

### Group Level
- `@BeforeGroups` / `@AfterGroups` - Group-specific setup/cleanup

### Data-Driven Testing
- `@DataProvider` - Supply test data
- `@Factory` - Create multiple test instances

## Running Tests

### All Tests
```bash
./gradlew test
```

### Specific Groups
```bash
./gradlew smokeTests      # Run smoke tests only
./gradlew regressionTests # Run regression tests only
```

### With TestNG XML
```bash
./gradlew test -Dtest.single=testng.xml
```

## Test APIs Used

- **JSONPlaceholder**: `https://jsonplaceholder.typicode.com/posts`
- **Reqres**: `https://reqres.in/api/users`

## Key Features

1. **Educational Comments**: Every annotation explained with use cases
2. **Real API Testing**: Uses public APIs for realistic scenarios
3. **Comprehensive Coverage**: All TestNG annotations demonstrated
4. **Best Practices**: Proper project structure and utilities
5. **Parallel Execution**: Configured for parallel test execution
6. **Detailed Reporting**: HTML and XML test reports
7. **Logging**: Structured logging with Logback

## Test Execution Flow

1. `@BeforeSuite` - Global setup
2. `@BeforeTest` - Test configuration
3. `@BeforeClass` - Class setup
4. `@BeforeGroups` - Group setup (if applicable)
5. `@BeforeMethod` - Method setup
6. `@Test` - Actual test execution
7. `@AfterMethod` - Method cleanup
8. `@AfterGroups` - Group cleanup (if applicable)
9. `@AfterClass` - Class cleanup
10. `@AfterTest` - Test cleanup
11. `@AfterSuite` - Global cleanup

This framework serves as a complete reference for TestNG annotations and RestAssured API testing patterns.
