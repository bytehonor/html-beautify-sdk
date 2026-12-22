package com.bytehonor.sdk.beautify.html.error;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.beautify.html.exception.HtmlBeautifyException;

public class HtmlBuilderSdkErrorTest {

    @Test
    public void testGetCode() {
        HtmlBeautifyException se = new HtmlBeautifyException("test");

        assertTrue("test".equals(se.getMessage()), "testGetCode should return 'true'");
    }

}
