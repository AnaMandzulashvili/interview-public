package com.practice.utils;

import java.util.HashMap;
import java.util.Map;

/**
 * Small text helpers used across the product.
 */
public final class TextUtils {

    private TextUtils() {
    }

    /**
     * Counts the vowels a, e, i, o, u. Upper and lower case both count.
     */
    public static int countVowels(String text) {
        int count = 0;
        String s =text.toLowerCase();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the most frequent character.
     * If several characters share the highest count, returns the one that appears first.
     */
    public static char mostFrequentChar(String text) {
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        char best = text.charAt(0);
        for (int i = 1; i < text.length(); i++) {
            char c = text.charAt(i);
            if (counts.get(c) > counts.get(best)) {
                best = c;
            }
        }
        return best;
    }

    /**
     * Checks whether the text reads the same in both directions. Case is ignored.
     */
    public static boolean isPalindrome(String text) {
        String low = text.toLowerCase();
        int left = 0;
        int right = low.length() - 1;
        while (left < right) {
            if (low.charAt(left) != low.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
