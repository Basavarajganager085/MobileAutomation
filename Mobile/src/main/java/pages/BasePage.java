package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import core.WaitHelper;

public abstract class BasePage {

    protected AppiumDriver driver;
    protected WaitHelper waitHelper;

    public BasePage(AppiumDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    protected void click(WebElement element) {
        waitHelper.waitFor(element, WaitHelper.WaitCondition.CLICKABLE);
        element.click();
    }

    protected void type(WebElement element, String text) {
        waitHelper.waitFor(element, WaitHelper.WaitCondition.VISIBLE);
        element.clear();
        element.sendKeys(text);
    }
}