package com.practice.tests;

import com.practice.ui.DynamicLoadingPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class DynamicLoadingUiTest extends BaseUiTest {

    @Test(groups = {"ui"})
    public void helloWorldAppearsAfterLoading() {
        DynamicLoadingPage loadingPage = new DynamicLoadingPage(page).open();
        loadingPage.start();

        assertTrue(loadingPage.isFinishTextVisible());
        assertEquals(loadingPage.finishText().textContent().trim(), "Hello World!");
    }
}
