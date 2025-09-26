package com.sixdog.effective_java.chapter2;

import com.sixdog.effective_java.chapter2.common.Lexicon;
import com.sixdog.effective_java.chapter2.common.SpellChecker;

/**
 * Item 5: Prefer dependency injection to hardwiring resources
 * @author sixdog
 * @since 2021/11/10
 */
public class Item5 {

    public static void main(String[] args) {
        new SpellChecker(new Lexicon());
    }
}
