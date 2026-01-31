package core;

import org.openqa.selenium.By;

public class ByConverter {

    public static PersistedLocator toPersisted(By by) {
        String raw = by.toString(); // e.g. By.xpath: //div[@id='x']

        if (raw.startsWith("By.id:"))
            return new PersistedLocator("Id", raw.replace("By.id: ", ""));

        if (raw.startsWith("By.xpath:"))
            return new PersistedLocator("xpath", raw.replace("By.xpath: ", ""));

        if (raw.startsWith("By.cssSelector:"))
            return new PersistedLocator("cssSelector", raw.replace("By.cssSelector: ", ""));

        if (raw.startsWith("By.name:"))
            return new PersistedLocator("name", raw.replace("By.name: ", ""));

        if (raw.startsWith("By.className:"))
            return new PersistedLocator("className", raw.replace("By.className: ", ""));

        if (raw.startsWith("By.linkText:"))
            return new PersistedLocator("linkText", raw.replace("By.linkText: ", ""));

        throw new IllegalArgumentException("Unsupported locator: " + raw);
    }

    public static By fromPersisted(PersistedLocator p) {
        return switch (p.type) {
            case "Id" -> By.id(p.value);
            case "xpath" -> By.xpath(p.value);
            case "cssSelector" -> By.cssSelector(p.value);
            case "name" -> By.name(p.value);
            case "className" -> By.className(p.value);
            case "linkText" -> By.linkText(p.value);
            default -> throw new IllegalArgumentException("Unknown locator type: " + p.type);
        };
    }
}
