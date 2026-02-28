package com.amazon.tests.base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base test class that manages Playwright lifecycle.
 * Each test method gets its own Browser / Page instance (thread-safe for parallel execution).
 */
public class BaseTest {

    // ThreadLocal ensures each parallel thread gets its own Playwright instance
    private static final ThreadLocal<Playwright> playwrightThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<Browser> browserThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> contextThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<Page> pageThreadLocal = new ThreadLocal<>();

    private static final String AMAZON_URL = "https://www.amazon.in";
    private static final double DEFAULT_TIMEOUT_MS = 15_000;

    @BeforeMethod
    public void setUp() {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setArgs(java.util.List.of("--start-maximized"))
        );

        BrowserContext context = browser.newContext(
                new Browser.NewContextOptions().setViewportSize(1920, 1080)
        );
        Page page = context.newPage();
        page.setDefaultTimeout(DEFAULT_TIMEOUT_MS);

        playwrightThreadLocal.set(playwright);
        browserThreadLocal.set(browser);
        contextThreadLocal.set(context);
        pageThreadLocal.set(page);

        page.navigate(AMAZON_URL);
        System.out.println("[" + Thread.currentThread().getName() + "] Navigated to " + AMAZON_URL);
    }

    @AfterMethod
    public void tearDown() {
        Page page = pageThreadLocal.get();
        BrowserContext context = contextThreadLocal.get();
        Browser browser = browserThreadLocal.get();
        Playwright playwright = playwrightThreadLocal.get();

        if (page != null) page.close();
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();

        pageThreadLocal.remove();
        contextThreadLocal.remove();
        browserThreadLocal.remove();
        playwrightThreadLocal.remove();

        System.out.println("[" + Thread.currentThread().getName() + "] Browser closed.");
    }

    protected Page getPage() {
        return pageThreadLocal.get();
    }
}
