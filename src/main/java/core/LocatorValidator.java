package core;
import org.openqa.selenium.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LocatorValidator {

    private WebDriver driver;

    public LocatorValidator(WebDriver driver) {
        this.driver = driver;
    }
public boolean isValid(By locator){
    try {
        driver.findElement(locator);
        return true;
    } catch ( NoSuchElementException e) {
        return false;
    }
}
}
