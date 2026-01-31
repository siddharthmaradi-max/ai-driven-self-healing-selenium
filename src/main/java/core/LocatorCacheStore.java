package core;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.*;

import org.openqa.selenium.By;

public class LocatorCacheStore {

    private static final File FILE = new File("locator-cache.json");
    private static final ObjectMapper mapper = new ObjectMapper();

    public static void save(Map<CacheKey, List<By>> cache) {
        try {
            List<CacheEntry> entries = new ArrayList<>();

            for (var entry : cache.entrySet()) {
                CacheKey key = entry.getKey();

                CacheEntry e = new CacheEntry();
                e.pageClass = key.getPage(); // ✅ FIX
                e.brokenLocator = key.getLocator(); // ✅ FIX
                e.healedLocators = entry.getValue()
                        .stream()
                        .map(ByConverter::toPersisted)
                        .toList();

                entries.add(e);
            }

            mapper.writerWithDefaultPrettyPrinter().writeValue(FILE, entries);
        } catch (Exception e) {
            System.err.println("❌ Failed to save locator cache: " + e.getMessage());
        }
    }

    public static Map<CacheKey, List<By>> load() {
        Map<CacheKey, List<By>> map = new HashMap<>();

        if (!FILE.exists())
            return map;

        try {
            CacheEntry[] entries = mapper.readValue(FILE, CacheEntry[].class);

            for (CacheEntry e : entries) {
                CacheKey key = new CacheKey(
                        Class.forName(e.pageClass),
                        By.xpath(e.brokenLocator.replace("By.xpath: ", "")));

                List<By> locators = e.healedLocators
                        .stream()
                        .map(ByConverter::fromPersisted)
                        .toList();

                map.put(key, locators);
            }
        } catch (Exception ex) {
            System.err.println("❌ Failed to load locator cache: " + ex.getMessage());
        }

        return map;
    }
}
