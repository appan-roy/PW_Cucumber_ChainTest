package steps;

import com.microsoft.playwright.Page;
import context.ScenarioContext;
import context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

public class StepDef {

    private final Page page;

    public StepDef(TestContext testContext) {
        this.page = testContext.getPage();
    }

    @Given("The login page is opened")
    public void the_login_page_is_opened() {
        page.locator("//a[text()='Form Authentication']").click();
        ScenarioContext.addStepLog("LoginPageOpened", "Login page is opened");
        ScenarioContext.attachBase64Screenshot(page, "Login_page_is_opened");
    }

    @When("User enters the username {string}")
    public void user_enters_the_username(String username) {
        page.locator("#username").fill(username);
        ScenarioContext.addStepLog("EnterUsername", "User enters the username");
        ScenarioContext.attachBase64Screenshot(page, "User_enters_the_username");
    }

    @When("User enters the password {string}")
    public void user_enters_the_password(String password) {
        page.locator("#password").fill(password);
        ScenarioContext.addStepLog("EnterPassword", "User enters the password");
        ScenarioContext.attachBase64Screenshot(page, "User_enters_the_password");
    }

    @When("User clicks on login button")
    public void user_clicks_on_login_button() {
        page.locator("//button").click();
        ScenarioContext.addStepLog("ClickLoginBtn", "User clicks on login button");
        ScenarioContext.attachBase64Screenshot(page, "User_clicks_on_login_button");
    }

    @Then("User should be able to login successfully")
    public void user_should_be_able_to_login_successfully() {
        String actMessage = page.locator("#flash").textContent();
        Assertions.assertThat(actMessage).contains("You logged into a secure area!");
        ScenarioContext.addStepLog("LoginSuccessful", "User logged in successfully");
        ScenarioContext.attachBase64Screenshot(page, "User_logged_in_successfully");
    }

    @When("User clicks on logout button")
    public void user_clicks_on_logout_button() {
        page.locator("//i[contains(text(),'Logout')]").click();
        ScenarioContext.addStepLog("ClickLogoutBtn", "User clicks on logout button");
        ScenarioContext.attachBase64Screenshot(page, "User_clicks_on_logout_button");
    }

    @Then("User should be able to logout successfully")
    public void user_should_be_able_to_logout_successfully() {
        String actMessage = page.locator("#flash").textContent();
        Assertions.assertThat(actMessage).contains("You logged out of the secure area!");
        ScenarioContext.addStepLog("LogoutSuccessful", "User logged out successfully");
        ScenarioContext.attachBase64Screenshot(page, "User_logged_out_successfully");
    }

    @Given("The add remove element page is opened")
    public void the_add_remove_element_page_is_opened() {
        page.locator("//a[text()='Add/Remove Elements']").click();
        ScenarioContext.addStepLog("AddRemoveElementPageOpened", "Add remove element page is opened");
        ScenarioContext.attachBase64Screenshot(page, "Add_remove_element_page_is_opened");
    }

    @When("User clicks on {string} button")
    public void user_clicks_on_button(String btnName) {
        page.locator("//button[text()='" + btnName + "']").click();
        ScenarioContext.addStepLog(btnName + "BtnClicked", "User clicks on " + btnName + " button");
        ScenarioContext.attachBase64Screenshot(page, "User_clicks_on_" + btnName + "_button");
    }

    @Then("User should be able to add element successfully")
    public void user_should_be_able_to_add_element_successfully() {
        Assertions.assertThat(page.locator("//button[text()='Delete']").isEnabled()).isTrue();
        ScenarioContext.addStepLog("AddElementSuccessful", "User adds element successfully");
        ScenarioContext.attachBase64Screenshot(page, "User_adds_element_successfully");
    }

    @Then("User should be able to remove element successfully")
    public void user_should_be_able_to_remove_element_successfully() {
        Assertions.assertThat(page.locator("//button").count()).isEqualTo(1);
        ScenarioContext.addStepLog("RemoveElementSuccessful", "User removes element successfully");
        ScenarioContext.attachBase64Screenshot(page, "User_removes_element_successfully");
    }

}
