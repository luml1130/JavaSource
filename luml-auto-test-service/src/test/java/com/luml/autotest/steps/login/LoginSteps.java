// src/test/java/com/luml/autotest/steps/LoginSteps.java
package com.luml.autotest.steps.login;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginSteps {

    private String currentMessage;
    private String inputUsername;
    private String inputPassword;

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        // 在实际 UI 自动化中，这里会调用 driver.get("login_url");
        System.out.println("Navigated to Login Page");
        currentMessage = "";
    }

    @When("the user enters username {string} and password {string}")
    public void the_user_enters_username_and_password(String username, String password) {
        this.inputUsername = username;
        this.inputPassword = password;
        System.out.println("Entered username: " + username + ", password: " + password);
    }

    @When("clicks the login button")
    public void clicks_the_login_button() {
        // 模拟业务逻辑判断
        if (inputUsername == null || inputUsername.isEmpty()) {
            currentMessage = "Username is required";
        } else if ("admin".equals(inputUsername) && "secret".equals(inputPassword)) {
            currentMessage = "Welcome to Dashboard";
        } else {
            currentMessage = "Invalid credentials";
        }
        System.out.println("Login button clicked. Result: " + currentMessage);
    }

    @Then("the user should see {string}")
    public void the_user_should_see(String expectedMessage) {
        assertEquals(expectedMessage, currentMessage,
                "Expected message mismatch. Actual: " + currentMessage);
    }
}
