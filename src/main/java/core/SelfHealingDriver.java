package core;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SelfHealingDriver {

    private final WebDriver driver;
    private final LocatorValidator validator;
    private final NativeFallbackResolver fallbackResolver;
    private final LLMHealer LLMHealer;

    public SelfHealingDriver(WebDriver driver) {
        this.driver = driver;
        this.validator = new LocatorValidator(driver);
        this.fallbackResolver = new NativeFallbackResolver();
        this.LLMHealer = new LLMHealer(new LLMClient());

    }

    public WebElement find(By original, Class<?> pageClass) {

    // 1️⃣ Original
    if (validator.isValid(original)) {
        return driver.findElement(original);
    }

    // 2️⃣ Native fallback
    for (By fallback : fallbackResolver.resolve(original)) {
        if (validator.isValid(fallback)) {
            return driver.findElement(fallback);
        }
    }

    // 3️⃣ Cache
    CacheKey key = new CacheKey(pageClass, original);
    List<By> cached = LocatorCache.get(key);

    if (cached != null) {
        for (By c : cached) {
            if (validator.isValid(c)) {
                return driver.findElement(c);
            }
        }
    }

    // 4️⃣ LLM (last resort)
    String dom = DomCleaner.clean(driver.getPageSource());
    List<By> healed = LLMHealer.suggest(original, dom);

    if (!healed.isEmpty()) {
        LocatorCache.put(key, healed);

        for (By c : healed) {
            if (validator.isValid(c)) {
                return driver.findElement(c);
            }
        }
    }

    throw new NoSuchElementException("Cannot heal locator: " + original);
}
}
