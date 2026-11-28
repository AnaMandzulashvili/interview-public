package com.practice.tests;

import com.microsoft.playwright.Page;
import com.practice.ui.BrowserManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseUiTest {

    protected Page page = BrowserManager.page();

    @BeforeMethod(alwaysRun = true)
    public void openBrowser() {
        BrowserManager.start();
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        BrowserManager.stop();
    }
}
