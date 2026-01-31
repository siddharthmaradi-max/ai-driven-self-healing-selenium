package core;

import java.util.*;
import org.openqa.selenium.By;

public class LocatorCache {

    private static final Map<CacheKey, List<By>> CACHE =
            LocatorCacheStore.load(); // 👈 load on startup

    public static List<By> get(CacheKey key) {
        return CACHE.get(key);
    }

    public static void put(CacheKey key, List<By> locators) {
        CACHE.put(key, locators);
        LocatorCacheStore.save(CACHE); // 👈 persist immediately
    }

    public static boolean contains(CacheKey key) {
        return CACHE.containsKey(key);
    }
}
