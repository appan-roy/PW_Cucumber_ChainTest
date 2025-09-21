package context;

import com.microsoft.playwright.Page;
import utils.BrowserFactory;

public class TestContext {

    private final Page page;

    public TestContext() {
        page = BrowserFactory.initBrowser("chrome", false);
    }

    public Page getPage() {
        return page;
    }

    public void close() {
        BrowserFactory.closeBrowser();
    }

}
