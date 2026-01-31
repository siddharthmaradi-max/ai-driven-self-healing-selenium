package core;

import org.openqa.selenium.By;

public class PromptBuilder {

    public static String build(By broken, String pageSource) {

        return """
Task:
Return ONLY a valid JSON object that matches the schema EXACTLY.

JSON schema (keys are CASE-SENSITIVE and MUST appear exactly once):
{
  "Id": "",
  "name": "",
  "xpath": "",
  "cssSelector": "",
  "className": "",
  "linkText": ""
}

Rules (STRICT):
- Output ONLY the JSON object. No explanations. No comments.
- Use ONLY the keys shown above, with EXACT casing.
- Every key must be present exactly once.
- All values must be strings.
- If a locator is not applicable, set its value to an empty string "".
- Use ONLY double quotes.
- Do NOT include any text before or after the JSON object.
- Do NOT repeat or reuse the broken locator.
- Suggest locators ONLY for elements that actually exist in the provided page source.

Broken locator (DO NOT reuse this):
%s

Page source (truncated and cleaned):
%s
""".formatted(broken, pageSource);
    }
}
