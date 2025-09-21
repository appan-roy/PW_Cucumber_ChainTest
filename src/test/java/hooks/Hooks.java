package hooks;

import com.microsoft.playwright.*;
import context.ScenarioContext;
import context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    private final TestContext testContext;

    public Hooks(TestContext context) {
        this.testContext = context;
    }

    @Before
    public void setUp(Scenario scenario) {
        ScenarioContext.set(scenario);
        testContext.getPage().navigate("https://the-internet.herokuapp.com");
    }

    @After
    public void tearDown() {
        ScenarioContext.clear();
        testContext.close();
    }

}
