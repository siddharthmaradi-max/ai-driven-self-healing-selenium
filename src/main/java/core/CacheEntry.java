package core;

import java.util.List;

public class CacheEntry {

    public String pageClass;
    public String brokenLocator;
    public List<PersistedLocator> healedLocators;

    public CacheEntry() {}
}
