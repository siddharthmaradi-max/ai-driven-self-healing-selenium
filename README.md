# 🤖 AI-Driven Self-Healing Test Automation Framework (Java + Selenium)

## 📌 Overview

This project is a **Java Selenium self-healing automation framework** that automatically recovers broken locators at runtime using a **local LLM (Ollama – llama3 / mistral)**.

The framework integrates **Page Object Model (POM)**, **native fallback strategies**, **LLM-based healing**, and **locator caching** to reduce test failures caused by UI changes.

---

## 🎯 Why This Framework?

UI changes frequently break Selenium tests. This framework:

- Detects broken locators automatically
- Heals them using AI (LLM)
- Caches healed locators for future runs
- Persists cache to disk (JSON)
- Works fully **offline**
- Does **not crash tests** if AI fails

---

## 🧠 High-Level Flow

Test
↓
Page Object (POM)
↓
SelfHealingDriver
├─ Try original locator
├─ Try native fallbacks (id / name)
├─ Check cache
├─ Ask LLM (last resort)
├─ Validate suggestions
├─ Cache + persist healed locators



---

## 📂 Project Structure
src
├── core
│ ├── SelfHealingDriver.java
│ ├── LocatorValidator.java
│ ├── NativeFallbackResolver.java
│ ├── LLMClient.java
│ ├── LLMHealer.java
│ ├── PromptBuilder.java
│ ├── LocatorSuggestions.java
│ ├── CacheKey.java
│ ├── LocatorCache.java
│ ├── LocatorCacheStore.java
│ ├── DomCleaner.java
│
├── pom
│ ├── BasePage.java
│ └── InstitutePage.java
│
├── Demo
│ └── BasicTest.java
│
└── locator-cache.json


---

## 🧩 Core Concepts

### 1️⃣ Page Object Model (POM)

- All locators stay inside page classes
- Tests never call Selenium directly
- Pages automatically use self-healing

Example:
```java
find(targetInstitution).click();


2️⃣ SelfHealingDriver

Responsible for:

- Trying original locator

- Trying native fallbacks

- Checking cache

- Calling LLM if needed

- Returning a valid WebElement

This is the brain of the framework.

3️⃣ Native Fallback Resolver

Before calling AI, the framework tries:

By.id()

By.name()

Extracted automatically from XPath.

This avoids unnecessary LLM calls.

4️⃣ LLM Healing (Ollama)

- Uses local Ollama REST API

- Strict JSON-only prompt

- Suggests multiple locator strategies

- Every suggestion is validated before use

Supported models:

- llama3 ✅ (recommended)

- mistral ✅

- llama2 ⚠ slow / verbose

5️⃣ Locator Cache
In-Memory Cache

Fast

Used during same JVM execution

Persistent Cache (JSON)

- Stored in locator-cache.json

- Survives JVM restarts

- Used on next test run

- Avoids repeated LLM calls

Cache key:

(PageClassName + BrokenLocator)

🧪 Example Usage
Page Object
public class InstitutePage extends BasePage {

    private final By targetInstitution =
        By.xpath("//div[@id='targetInstitution_DoesNotexist']");

    public InstitutePage(WebDriver driver) {
        super(driver);
    }

    public void clickTargetInstitution() {
        find(targetInstitution).click();
    }
}

Test
InstitutePage page = new InstitutePage(driver);
page.clickTargetInstitution();


Even if the locator is broken, the test continues.

🛡 Error Handling

LLM failures do NOT fail tests

Invalid AI responses are ignored

Framework fails explicitly only if nothing works

Safe for CI pipelines

⚙ Requirements

Java 17+

Selenium 4.x

ChromeDriver

Ollama installed and running

Model pulled (example):

ollama pull llama3

🚀 Future Enhancements

Auto-update Page Objects

Healing reports (HTML)

Confidence scoring

Shadow DOM healing

Parallel execution support

✅ Summary

This framework:

Reduces flaky tests

Minimizes locator maintenance

Uses AI responsibly

Keeps POM clean

Works offline

Scales well for real projects
