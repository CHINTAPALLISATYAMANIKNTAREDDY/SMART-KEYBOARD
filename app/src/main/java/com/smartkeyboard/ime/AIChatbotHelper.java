package com.smartkeyboard.ime;

import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import okhttp3.*;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class AIChatbotHelper {
    
    private static final String API_URL = "https://api.groq.com/openai/v1/chat/completions";
    private static final String API_KEY = "YOUR_GROQ_API_KEY_HERE"; // Replace with your actual API key
    private static final String TAG = "AIChatbot";
    
    private OkHttpClient client;
    private Gson gson;
    
    public AIChatbotHelper() {
        client = new OkHttpClient.Builder()
                .connectTimeout(15, TimeUnit.SECONDS)
                .readTimeout(15, TimeUnit.SECONDS)
                .build();
        gson = new Gson();
    }
    
    // Fix grammar and spelling
    public String fixGrammar(String text) {
        return callAI("Fix grammar and spelling errors in this text. Return ONLY the corrected text, no explanations:\n\n" + text);
    }
    
    // Make text more formal
    public String makeFormal(String text) {
        return callAI("Rewrite this text to be more formal and professional. Return ONLY the rewritten text:\n\n" + text);
    }
    
    // Make text more casual
    public String makeCasual(String text) {
        return callAI("Rewrite this text to be more casual and friendly. Return ONLY the rewritten text:\n\n" + text);
    }
    
    // Make text shorter
    public String makeShorten(String text) {
        return callAI("Summarize this text to be shorter while keeping the main message. Return ONLY the shortened version:\n\n" + text);
    }
    
    // Make text longer
    public String makeExpand(String text) {
        return callAI("Expand this text with more details and context. Return ONLY the expanded version:\n\n" + text);
    }
    
    // Generate smart reply
    public String generateReply(String incomingMessage) {
        return callAI("Generate a short, natural reply to this message:\n\n\"" + incomingMessage + "\"\n\nReturn ONLY the reply, nothing else.");
    }
    
    // Continue writing
    public String continueText(String text) {
        return callAI("Continue writing this text naturally:\n\n" + text);
    }
    
    // Translate to any language
    public String translateTo(String text, String targetLanguage) {
        String langName = LanguageManager.getLanguageName(targetLanguage);
        return callAI("Translate this text to " + langName + ". Return ONLY the translation:\n\n" + text);
    }
    
    // Explain text in simple words
    public String explainSimple(String text) {
        return callAI("Explain this in simple words:\n\n" + text);
    }
    
    // Generate email response
    public String generateEmailResponse(String emailContent) {
        return callAI("Write a professional email response to:\n\n" + emailContent);
    }
    
    // Main AI call function
    private String callAI(String prompt) {
        try {
            JsonObject message1 = new JsonObject();
            message1.addProperty("role", "system");
            message1.addProperty("content", "You are a helpful AI writing assistant. Be concise and direct.");
            
            JsonObject message2 = new JsonObject();
            message2.addProperty("role", "user");
            message2.addProperty("content", prompt);
            
            JsonArray messages = new JsonArray();
            messages.add(message1);
            messages.add(message2);
            
            JsonObject requestBody = new JsonObject();
            requestBody.addProperty("model", "mixtral-8x7b-32768");
            requestBody.add("messages", messages);
            requestBody.addProperty("temperature", 0.7);
            requestBody.addProperty("max_tokens", 500);
            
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
                
                String result = jsonResponse
                    .getAsJsonArray("choices")
                    .get(0).getAsJsonObject()
                    .getAsJsonObject("message")
                    .get("content").getAsString().trim();
                
                // Remove quotes if AI wrapped result
                if (result.startsWith("\"") && result.endsWith("\"")) {
                    result = result.substring(1, result.length() - 1);
                }
                
                return result;
            }
            
        } catch (Exception e) {
            Log.e(TAG, "AI Error: " + e.getMessage());
        }
        
        return null;
    }
}
