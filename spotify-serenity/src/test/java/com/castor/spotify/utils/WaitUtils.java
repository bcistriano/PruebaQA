package com.castor.spotify.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
    public static void waitForCondition(WebDriver driver, ExpectedCondition<Boolean> condition, long seconds) {
        new WebDriverWait(driver, java.time.Duration.ofSeconds(seconds)).until(condition);
    }
}
