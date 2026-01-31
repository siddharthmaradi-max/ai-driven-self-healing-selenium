package core;

import java.util.Objects;
import org.openqa.selenium.By;

public class CacheKey {

    private final String page;
    private final String locator;

    public CacheKey(Class<?> pageClass, By broken) {
        this.page = pageClass.getName();
        this.locator = broken.toString();
    }

    // ✅ ADD THESE GETTERS
    public String getPage() {
        return page;
    }

    public String getLocator() {
        return locator;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CacheKey)) return false;
        CacheKey key = (CacheKey) o;
        return Objects.equals(page, key.page) &&
               Objects.equals(locator, key.locator);
    }

    @Override
    public int hashCode() {
        return Objects.hash(page, locator);
    }
}
