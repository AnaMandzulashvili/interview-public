# xm-debug-challenge-2

A small Java test automation framework used as a debugging exercise, round two.
Start with [TASK.md](TASK.md).

## Stack

| Tool | Used for |
|---|---|
| Java 21 | language |
| Gradle (wrapper) | build and test runs |
| TestNG | test runner, data providers, groups, parallel |
| REST Assured + Jackson | API tests and JSON to POJO mapping |
| Playwright for Java | UI tests |
| GitHub Actions | CI |

## Structure

```
src/main/java/com/practice/utils/TextUtils.java     code under unit test
src/test/java/com/practice/
    config/Config.java                              reads config.properties, -D overrides
    api/User.java, Comment.java, Todo.java          POJOs
    api/JsonPlaceholderClient.java                  REST Assured client, one method per endpoint
    ui/BrowserManager.java                          ThreadLocal Playwright, browser, context, page
    ui/DynamicLoadingPage.java                      page object
    ui/CheckboxesPage.java                          page object
    tests/BaseUiTest.java                           browser setup and teardown
    tests/TextUtilsTest.java                        unit tests with DataProviders
    tests/UsersApiTest.java, CommentsApiTest.java,
          TodosApiTest.java                         API tests
    tests/DynamicLoadingUiTest.java,
          CheckboxesUiTest.java                     UI tests
src/test/resources/
    config.properties                               URLs and browser settings
    testng.xml                                      suite, parallel methods, 2 threads
```

## Run

```
./gradlew test
```
