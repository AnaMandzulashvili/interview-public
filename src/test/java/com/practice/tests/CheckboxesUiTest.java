package com.practice.tests;

import com.practice.ui.CheckboxesPage;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckboxesUiTest extends BaseUiTest {

    @Test(groups = {"ui"})
    public void firstCheckboxCanBeChecked() {
        CheckboxesPage checkboxesPage = new CheckboxesPage(page).open();

        assertThat(checkboxesPage.checkbox(0)).not().isChecked();
        checkboxesPage.checkbox(0).check();
        assertThat(checkboxesPage.checkbox(0)).isChecked();
    }
}
