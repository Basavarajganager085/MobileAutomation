package core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitHelper {

    private static final Duration DEFAULT_TIMEOUT =
            Duration.ofSeconds(ConfigReader.getInt("defaultTimeoutSeconds"));

    private final WebDriver driver;

    public WaitHelper(WebDriver driver) {
        this.driver = driver;
    }

    public enum WaitCondition {
        VISIBLE, CLICKABLE, NOT_EXIST
    }

    public boolean waitFor(WebElement element, WaitCondition condition) {
        return waitFor(element, condition, DEFAULT_TIMEOUT);
    }

    public boolean waitFor(WebElement element, WaitCondition condition, Duration timeout) {
        WebDriverWait wait = new WebDriverWait(driver, timeout);
        try {
            switch (condition) {
                case VISIBLE:
                    wait.until(ExpectedConditions.visibilityOf(element));
                    break;
                case CLICKABLE:
                    wait.until(ExpectedConditions.elementToBeClickable(element));
                    break;
                case NOT_EXIST:
                    wait.until(ExpectedConditions.invisibilityOf(element));
                    break;
            }
            return true;
        } catch (TimeoutException e) {
            System.err.println("Timed out waiting for " + condition + " on " + element);
            return false;
        }
    }
}