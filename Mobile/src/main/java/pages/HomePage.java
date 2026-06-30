package pages;

import core.WaitHelper;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {

    @AndroidFindBy(id = "welcome_banner")
    private WebElement welcomeBanner;

    public HomePage(AppiumDriver driver) {
        super(driver);
    }

    public boolean isWelcomeBannerDisplayed() {
        return waitHelper.waitFor(welcomeBanner, WaitHelper.WaitCondition.VISIBLE);
    }
}