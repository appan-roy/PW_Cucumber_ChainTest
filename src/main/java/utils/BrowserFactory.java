package utils;

import com.microsoft.playwright.*;

public class BrowserFactory {

    // ThreadLocal objects
    public static ThreadLocal<Playwright> tlPlaywright = new ThreadLocal<>();
    public static ThreadLocal<Browser> tlBrowser = new ThreadLocal<>();
    public static ThreadLocal<BrowserContext> tlBrowserContext = new ThreadLocal<>();
    public static ThreadLocal<Page> tlPage = new ThreadLocal<>();

    // ThreadLocal getter methods
    public static Playwright getPlaywright() {
        return tlPlaywright.get();
    }

    public static Browser getBrowser() {
        return tlBrowser.get();
    }

    public static BrowserContext getBrowserContext() {
        return tlBrowserContext.get();
    }

    public static Page getPage() {
        return tlPage.get();
    }

    /**
     * Initialize the browser and return a Page.
     *
     * This will only create new instances if they don't exist
     * in the current thread's context.
     */
    public static Page initBrowser(String browserName, boolean headlessFlag) {

        System.out.println("Browser name : " + browserName);

        if (tlPlaywright.get() == null) {
            tlPlaywright.set(Playwright.create());
        }

        switch (browserName.toLowerCase()) {
            case "chromium" ->
                    tlBrowser.set(getPlaywright().chromium().launch(new BrowserType.LaunchOptions().setHeadless(headlessFlag)));
            case "chrome" ->
                    tlBrowser.set(getPlaywright().chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(headlessFlag)));
            case "firefox" ->
                    tlBrowser.set(getPlaywright().firefox().launch(new BrowserType.LaunchOptions().setHeadless(headlessFlag)));
            default -> System.out.println("Please pass the correct browser");
        }

        if (tlBrowserContext.get() == null) {
            tlBrowserContext.set(getBrowser().newContext());
        }

        if (tlPage.get() == null) {
            tlPage.set(getBrowserContext().newPage());
        }

        // return page;
        return getPage();

    }

    /**
     * Tear down and clean up resources for this thread.
     */
    public static void closeBrowser() {
        try {
            if (tlPage.get() != null) {
                tlPage.get().close();
            }
            if (tlBrowserContext.get() != null) {
                tlBrowserContext.get().close();
            }
            if (tlBrowser.get() != null) {
                tlBrowser.get().close();
            }
            if (tlPlaywright.get() != null) {
                tlPlaywright.get().close();
            }
        } finally {
            // Clear ThreadLocal to avoid memory leaks
            tlPage.remove();
            tlBrowserContext.remove();
            tlBrowser.remove();
            tlPlaywright.remove();
        }
    }

}