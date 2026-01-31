package core;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class LLMClient {

    private final HttpClient httpClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public LLMClient() {
        this.httpClient = HttpClient.newHttpClient();
    }

    public String call(String prompt) {

        try {
            // ✅ Build request as an object (NOT string)
            Map<String, Object> payload = Map.of(
                "model", "llama3",
                "prompt", prompt,
                "stream", false,
                "options", Map.of(
                    "temperature", 0.0,
                    "num_predict", 256
                )
            );

            // ✅ Let Jackson handle JSON serialization
            String requestBody = mapper.writeValueAsString(payload);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:11434/api/generate"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            // 🔍 Debug (keep while developing)
            System.out.println("🔵 RAW LLM RESPONSE:");
            System.out.println(response.body());

            return extractResponse(response.body());

        } catch (Exception e) {
            System.err.println("❌ LLM error: " + e.getMessage());
            return "";
        }
    }

    // ✅ Proper JSON parsing (no string hacks)
    private String extractResponse(String body) {
        try {
            JsonNode root = mapper.readTree(body);
            JsonNode responseNode = root.get("response");

            if (responseNode == null || responseNode.isNull()) {
                return "";
            }

            return responseNode.asText(); // clean, unescaped JSON
        } catch (Exception e) {
            System.err.println("❌ Failed to parse LLM JSON: " + e.getMessage());
            return "";
        }
    }
}
