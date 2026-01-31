package Demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import pom.InstitutePage;

public class BasicTest {

    public static void main(String[] args) {

        System.out.println("\n=== Starting Selenium Test ===");

        ChromeOptions options = new ChromeOptions();
        WebDriver driver = null;

        try {
            driver = new ChromeDriver(options);

            driver.get("https://rahulshettyacademy.com/client/#/auth/login");
            Thread.sleep(2000);

            System.out.println("Page Title: " + driver.getTitle());

            // ✅ Create Page Object
            InstitutePage institutePage = new InstitutePage(driver);

            // ✅ Call business action (NOT locator)
            institutePage.clickTargetInstitution();
            Thread.sleep(2000);

            System.out.println("✅ Element found and clicked using self-healing");

        } catch (Exception e) {
            System.err.println("Error during Selenium test:");
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
