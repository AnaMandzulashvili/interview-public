package com.practice.ui;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.practice.config.Config;

/**
 * Page object for the-internet.herokuapp.com/dynamic_loading/2.
 * After clicking Start, a loading bar runs and then "Hello World!" is rendered.
 */
public class DynamicLoadingPage {

    private final Page page;
    private final Locator startButton;
    private final Locator finishText;

    public DynamicLoadingPage(Page page) {
        this.page = page;
        this.startButton = page.locator("#start button");
        this.finishText = page.locator("#finish");
    }

    public DynamicLoadingPage open() {
        page.navigate(Config.baseUrl() + "/dynamic_loading/2");
        return this;
    }

    public void start() {
        startButton.click();
    }

    public boolean isFinishTextVisible() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return finishText.isVisible();
    }

    public Locator finishText() {
        return finishText;
    }
}
