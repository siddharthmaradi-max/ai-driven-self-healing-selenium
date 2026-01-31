package core;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;

public class NativeFallbackResolver {

    public List<By> resolve(By original) {

        List<By> fallbacks = new ArrayList<>();
        String locatorString = original.toString();

        if (locatorString.startsWith("By.xpath")) {

            // Normalize XPath (VERY IMPORTANT)
            String xpath = locatorString
                    .replace("By.xpath: ", "")
                    .replaceAll("\\s*=\\s*", "=")
                    .trim();

            // Case 1: XPath contains @id
            if (xpath.contains("@id='")) {
                String id = extractValue(xpath, "@id='", "'");
                if (id != null && !id.isEmpty()) {
                    fallbacks.add(By.id(id));
                }
            }

            // Case 2: XPath contains @name
            if (xpath.contains("@name='")) {
                String name = extractValue(xpath, "@name='", "'");
                if (name != null && !name.isEmpty()) {
                    fallbacks.add(By.name(name));
                }
            }
        }

        return fallbacks;
    }

    private String extractValue(String source, String start, String end) {
        try {
            int startIndex = source.indexOf(start) + start.length();
            int endIndex = source.indexOf(end, startIndex);
            return source.substring(startIndex, endIndex);
        } catch (Exception e) {
            return null;
        }
    }
}
