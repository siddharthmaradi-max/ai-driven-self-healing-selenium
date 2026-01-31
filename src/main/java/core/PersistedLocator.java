package core;

public class PersistedLocator {

    public String type;   // id, xpath, cssSelector, name, className, linkText
    public String value;

    public PersistedLocator() {}

    public PersistedLocator(String type, String value) {
        this.type = type;
        this.value = value;
    }
}
