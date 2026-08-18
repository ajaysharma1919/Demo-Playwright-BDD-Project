package factory;

import com.microsoft.playwright.*;

public class PlaywrightFactory {
    private static ThreadLocal<Playwright> tlPlaywright = new ThreadLocal<>();
    private static ThreadLocal<Browser> tlBrowser = new ThreadLocal<>();
    private static ThreadLocal<BrowserContext> tlBrowserContext = new ThreadLocal<>();
    private static ThreadLocal<Page> tlPage = new ThreadLocal<>();

    public static Page initBrowser(String browserName) {
        tlPlaywright.set(Playwright.create());
        
        // Read the "headless" property from Maven execution. Default to "true" for CI.
        String headlessProperty = System.getProperty("headless", "true");
        boolean isHeadless = Boolean.parseBoolean(headlessProperty);

        if (browserName.equalsIgnoreCase("chromium")) {
            tlBrowser.set(getPlaywright().chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(isHeadless)
            ));
        }
        
        tlBrowserContext.set(getBrowser().newContext());
        tlPage.set(getBrowserContext().newPage());
        return getPage();
    }

    public static Playwright getPlaywright() { return tlPlaywright.get(); }
    public static Browser getBrowser() { return tlBrowser.get(); }
    public static BrowserContext getBrowserContext() { return tlBrowserContext.get(); }
    public static Page getPage() { return tlPage.get(); }
}