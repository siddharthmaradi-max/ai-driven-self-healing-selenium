package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import core.SelfHealingDriver;

public abstract class BasePage {

    protected final SelfHealingDriver driver;

    protected BasePage(WebDriver webDriver) {
        this.driver = new SelfHealingDriver(webDriver);
    }

    protected WebElement find(By locator) {
        return driver.find(locator, this.getClass());
    }
}
