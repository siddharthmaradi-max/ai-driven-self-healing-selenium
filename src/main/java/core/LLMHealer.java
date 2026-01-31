package core;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;

import com.fasterxml.jackson.databind.ObjectMapper;

public class LLMHealer {
    
    private final LLMClient client;
    private final ObjectMapper mapper = new ObjectMapper();
    
     public LLMHealer(LLMClient client) {
        this.client = client;
    }

    public List<By> suggest(By broken,String pageSource){
        List<By> candidates = new ArrayList<>();
        try{
            String prompt = PromptBuilder.build(broken, pageSource);
            System.out.println("🤖 Asking LLM for locator suggestions...");
            String response = client.call(prompt);
            LocatorSuggestions suggestions= mapper.readValue(response, LocatorSuggestions.class);

            if(notEmpty(suggestions.Id)){
                candidates.add(By.id(suggestions.Id));
            }
            if (notEmpty(suggestions.name))
                candidates.add(By.name(suggestions.name));

            if (notEmpty(suggestions.cssSelector))
                candidates.add(By.cssSelector(suggestions.cssSelector));

            if (notEmpty(suggestions.xpath))
                candidates.add(By.xpath(suggestions.xpath));

            if (notEmpty(suggestions.className))
                candidates.add(By.className(suggestions.className));

            if (notEmpty(suggestions.linkText))
                candidates.add(By.linkText(suggestions.linkText));
        } catch (Exception e) {
            // swallow LLM errors — framework must survive
        }
        return candidates;
    }
    private boolean notEmpty(String value) {
        return value != null && !value.isBlank();
}
}