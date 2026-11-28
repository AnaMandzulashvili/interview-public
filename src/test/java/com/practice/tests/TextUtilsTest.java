package com.practice.tests;

import com.practice.utils.TextUtils;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class TextUtilsTest {

    @DataProvider(name = "vowels")
    public Object[][] vowelsData() {
        return new Object[][] {
                {"leetcode", 4},
                {"rhythm", 0},
                {"AEIOU", 5},
                {"", 0}
        };
    }

    @Test(dataProvider = "vowels", groups = {"unit"})
    public void countVowels(String input, int expected) {
        assertEquals(TextUtils.countVowels(input), expected);
    }

    @DataProvider(name = "mostFrequent")
    public Object[][] mostFrequentData() {
        return new Object[][] {
                {"hello", 'l'},
                {"aabbbc", 'b'},
                {"abab", 'a'},
                {"z", 'z'}
        };
    }

    @Test(dataProvider = "mostFrequent", groups = {"unit"})
    public void mostFrequentChar(String input, char expected) {
        assertEquals(TextUtils.mostFrequentChar(input), expected);
    }

    @DataProvider(name = "palindromes")
    public Object[][] palindromeData() {
        return new Object[][] {
                {"Madam", true},
                {"racecar", true},
                {"hello", false}
        };
    }

    @Test(dataProvider = "palindromes", groups = {"unit", "smoke"})
    public void isPalindrome(String input, boolean expected) {
        assertEquals(TextUtils.isPalindrome(input), expected);
    }
}
