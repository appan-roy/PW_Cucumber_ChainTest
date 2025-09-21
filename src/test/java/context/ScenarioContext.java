package context;

import com.microsoft.playwright.Page;
import io.cucumber.java.Scenario;

import java.util.Base64;

public class ScenarioContext {

    private static final ThreadLocal<Scenario> currentScenario = new ThreadLocal<>();

    public static void set(Scenario scenario) {
        currentScenario.set(scenario);
    }

    public static Scenario get() {
        return currentScenario.get();
    }

    public static void clear() {
        currentScenario.remove();
    }

    public static void addStepLog(String name, String description) {
        ScenarioContext.get().attach(description, "text/plain", name);
    }

    public static void attachScreenshot(Page page, String screenshotName) {
        byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
        ScenarioContext.get().attach(screenshot, "image/png", screenshotName);
    }

    public static String captureAsBase64(Page page) {
        byte[] screenshotBytes = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
        return Base64.getEncoder().encodeToString(screenshotBytes);
    }

    public static void attachBase64Screenshot(Page page, String screenshotName) {
        String base64 = captureAsBase64(page);
        byte[] decoded = Base64.getDecoder().decode(base64);
        ScenarioContext.get().attach(decoded, "image/png", screenshotName);
    }

}
