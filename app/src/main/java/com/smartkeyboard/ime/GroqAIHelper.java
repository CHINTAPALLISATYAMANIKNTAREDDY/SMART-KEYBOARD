package com.smartkeyboard.ime;

import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import okhttp3.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class GroqAIHelper {

    private static final String API_URL = "https://api.groq.com/openai/v1/chat/completions";
    private static final String API_KEY = "YOUR_GROQ_API_KEY_HERE"; // Replace with your actual API key
    private static final String TAG = "GroqAIHelper";

    private OkHttpClient client;
    private Gson gson;

    public GroqAIHelper() {
        client = new OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(10, TimeUnit.SECONDS)
                .build();
        gson = new Gson();
    }

    public List<String> getSuggestions(String word, String language) {
        try {
            String languageName = getLanguageName(language);
            
            JsonObject message1 = new JsonObject();
            message1.addProperty("role", "system");
            message1.addProperty("content", 
                "You are a keyboard word suggestion assistant. Provide 3 word completion suggestions in " + languageName + ".");

            JsonObject message2 = new JsonObject();
            message2.addProperty("role", "user");
            message2.addProperty("content", 
                "User typed: \"" + word + "\"\n\nGive 3 word suggestions, one per line:");

            JsonArray messages = new JsonArray();
            messages.add(message1);
            messages.add(message2);

            JsonObject requestBody = new JsonObject();
            requestBody.addProperty("model", "mixtral-8x7b-32768");
            requestBody.add("messages", messages);
            requestBody.addProperty("temperature", 0.3);
            requestBody.addProperty("max_tokens", 50);

            Request request = new Request.Builder()
                    .url(API_URL)
                    .post(RequestBody.create(
                        requestBody.toString(),
                        MediaType.parse("application/json")
                    ))
                    .addHeader("Authorization", "Bearer " + API_KEY)
                    .addHeader("Content-Type", "application/json")
                    .build();

            Response response = client.newCall(request).execute();
            
            if (response.isSuccessful() && response.body() != null) {
                String responseBody = response.body().string();
                JsonObject jsonResponse = gson.fromJson(responseBody, JsonObject.class);
                
                String content = jsonResponse
                    .getAsJsonArray("choices")
                    .get(0).getAsJsonObject()
                    .getAsJsonObject("message")
                    .get("content").getAsString();

                String[] suggestions = content.split("\n");
                List<String> result = new ArrayList<>();
                
                for (String s : suggestions) {
                    String cleaned = s.replaceAll("^\\d+[.)]\\s*", "").trim();
                    if (!cleaned.isEmpty()) {
                        result.add(cleaned);
                    }
                }
                
                return result.subList(0, Math.min(3, result.size()));
            }
            
        } catch (Exception e) {
            Log.e(TAG, "Error getting suggestions: " + e.getMessage());
        }
        
        return getDefaultSuggestions(word, language);
    }

    public String translate(String text, String fromLang, String toLang) {
        try {
            String fromLanguage = getLanguageName(fromLang);
            String toLanguage = getLanguageName(toLang);
            
            JsonObject message1 = new JsonObject();
            message1.addProperty("role", "system");
            message1.addProperty("content", 
                "You are a translation assistant. Translate from " + fromLanguage + " to " + toLanguage + ". Return ONLY the translation, no explanations.");

            JsonObject message2 = new JsonObject();
            message2.addProperty("role", "user");
            message2.addProperty("content", "Translate: " + text);

            JsonArray messages = new JsonArray();
            messages.add(message1);
            messages.add(message2);

            JsonObject requestBody = new JsonObject();
            requestBody.addProperty("model", "mixtral-8x7b-32768");
            requestBody.add("messages", messages);
            requestBody.addProperty("temperature", 0.3);
            requestBody.addProperty("max_tokens", 100);

            Request request = new Request.Builder()
                    .url(API_URL)
                    .post(RequestBody.create(
                        requestBody.toString(),
                        MediaType.parse("application/json")
                    ))
                    .addHeader("Authorization", "Bearer " + API_KEY)
                    .addHeader("Content-Type", "application/json")
                    .build();

            Response response = client.newCall(request).execute();
            
            if (response.isSuccessful() && response.body() != null) {
                String responseBody = response.body().string();
                JsonObject jsonResponse = gson.fromJson(responseBody, JsonObject.class);
                
                return jsonResponse
                    .getAsJsonArray("choices")
                    .get(0).getAsJsonObject()
                    .getAsJsonObject("message")
                    .get("content").getAsString().trim();
            }
            
        } catch (Exception e) {
            Log.e(TAG, "Error translating: " + e.getMessage());
        }
        
        return text;
    }

    private String getLanguageName(String code) {
        switch (code) {
            case "en": return "English";
            case "te": return "Telugu";
            case "hi": return "Hindi";
            default: return "English";
        }
    }

    private List<String> getDefaultSuggestions(String word, String language) {
        // Simple default suggestions
        return Arrays.asList(word, word + "s", word + "ing");
    }
}
