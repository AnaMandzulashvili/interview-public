package com.practice.ui;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.practice.config.Config;

/**
 * Every thread gets its own Playwright, browser, context and page.
 */
public class BrowserManager {

    private static final ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    private static final ThreadLocal<Browser> browser = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> context = new ThreadLocal<>();
    private static final ThreadLocal<Page> page = new ThreadLocal<>();

    public static void start() {
        playwright.set(Playwright.create());
        browser.set(playwright.get().chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(Config.headless())));
        context.set(browser.get().newContext());
        page.set(context.get().newPage());
        page.get().setDefaultTimeout(10000);
        page.get().setDefaultNavigationTimeout(30000);
        PlaywrightAssertions.setDefaultAssertionTimeout(10000);
    }

    public static Page page() {
        return page.get();
    }

    public static void stop() {
        if (context.get() != null) {
            context.get().close();
        }
        if (browser.get() != null) {
            browser.get().close();
        }
        if (playwright.get() != null) {
            playwright.get().close();
        }
        page.remove();
        context.remove();
        browser.remove();
        playwright.remove();
    }
}
