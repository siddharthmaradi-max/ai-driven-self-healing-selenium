package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InstitutePage extends BasePage {

    private final By targetInstitution =
        By.xpath("//div[text()=\"Register\"]");

    public InstitutePage(WebDriver driver) {
        super(driver);
    }

    public void clickTargetInstitution() {
        find(targetInstitution).click();
    }
}