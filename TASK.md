# Live Coding Task 2: The Next Sprint

## Context

Last week you fixed the framework (TestNG platform, config key, thread safe browser, parallel run).
This week a teammate added new coverage and opened a pull request:

* two text helpers, `countVowels` and `mostFrequentChar` (unit tests)
* users, comments and todos of jsonplaceholder.typicode.com (API tests)
* the dynamic loading and checkboxes pages of the-internet.herokuapp.com (UI tests)

The teammate says **"All green on my machine, ready to merge."** You are the reviewer.

API docs: https://jsonplaceholder.typicode.com/guide/

## Your tasks

Work in this order. Talk through what you see, out loud and in English.

1. **Clone and run.** Run `./gradlew test --rerun-tasks`. It is green. How many tests ran? How many tests exist in the project? Explain the difference and fix it so that every test runs.
2. **Fix the failures.** Find the root cause of every failing test. For each one decide whether the bug is in the **application code**, the **framework** or the **test itself**, and fix it in the right place. Read the stack trace before you touch any code.
3. **The loading test.** When you reach `DynamicLoadingUiTest`, explain why the current way of waiting is wrong and replace it with a proper wait. Make sure your fix does not just raise a number until it passes.
4. **Code review.** One API test passes but can never fail. Find it, explain why it proves nothing and rewrite its assertions so that it really checks the filter.
5. **Add negative tests.** Add two API tests:
   * `GET /users/999` returns **404**
   * comments for post **999** return **200 with an empty array**

   Before you write them, explain why the two status codes are different.
6. **Pull request.** Same Git flow as last time. In the PR description, list every problem: symptom, root cause, fix.

## Rules

* Do not delete or skip a test to make the build green.
* Do not change expected values in a test unless you can prove the test is wrong.
* One commit per fix.

## Useful commands

```
./gradlew test --rerun-tasks                                 all tests, always rerun
./gradlew test --tests "*UsersApiTest*" --rerun-tasks        one class
./gradlew test -Dheadless=false --rerun-tasks                visible browser
```

Windows PowerShell: use `.\gradlew` instead of `./gradlew`.

Report: `build/reports/tests/test/index.html`

## Time box

60 to 90 minutes. How you investigate matters as much as the result.
