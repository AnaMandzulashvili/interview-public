package com.practice.ui;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.practice.config.Config;

/**
 * Page object for the-internet.herokuapp.com/checkboxes.
 */
public class CheckboxesPage {

    private final Page page;
    private final Locator checkboxes;

    public CheckboxesPage(Page page) {
        this.page = page;
        this.checkboxes = page.locator("#checkboxes input[type='checkbox']");
    }

    public CheckboxesPage open() {
        page.navigate(Config.baseUrl() + "/checkboxes");
        return this;
    }

    public Locator checkbox(int index) {
        return checkboxes.nth(index);
    }
}
