package com.smartkeyboard.ime;

import android.app.Notification;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.speech.tts.TextToSpeech;
import android.util.Log;

import java.util.Locale;

public class MessageReaderService extends NotificationListenerService {
    
    private static final String TAG = "MessageReaderService";
    private TextToSpeech tts;
    private SharedPreferences prefs;
    private boolean isEnabled = false;

    @Override
    public void onCreate() {
        super.onCreate();
        
        prefs = getSharedPreferences("keyboard_settings", Context.MODE_PRIVATE);
        isEnabled = prefs.getBoolean("tts_enabled", false);
        
        // Initialize TTS
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.ENGLISH);
                Log.d(TAG, "TTS initialized successfully");
            } else {
                Log.e(TAG, "TTS initialization failed");
            }
        });
    }

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        if (!isEnabled) return;
        
        // Check if from WhatsApp, Messages, etc.
        String packageName = sbn.getPackageName();
        if (!isMessagingApp(packageName)) return;
        
        Notification notification = sbn.getNotification();
        Bundle extras = notification.extras;
        
        String title = extras.getString(Notification.EXTRA_TITLE);
        String text = extras.getCharSequence(Notification.EXTRA_TEXT) != null 
            ? extras.getCharSequence(Notification.EXTRA_TEXT).toString() 
            : "";
        
        if (title != null && !text.isEmpty()) {
            speakMessage(title, text);
        }
    }

    private boolean isMessagingApp(String packageName) {
        return packageName.equals("com.whatsapp") ||
               packageName.equals("com.whatsapp.w4b") ||
               packageName.equals("com.facebook.orca") || // Messenger
               packageName.equals("com.google.android.apps.messaging") || // Messages
               packageName.equals("com.instagram.android") ||
               packageName.equals("com.telegram.messenger") ||
               packageName.equals("org.telegram.messenger") ||
               packageName.equals("com.android.mms"); // Default SMS
    }

    private void speakMessage(String sender, String message) {
        if (tts == null) return;
        
        String language = prefs.getString("tts_language", "en");
        
        // Set language for TTS
        switch (language) {
            case "te":
                tts.setLanguage(new Locale("te", "IN"));
                break;
            case "hi":
                tts.setLanguage(new Locale("hi", "IN"));
                break;
            default:
                tts.setLanguage(Locale.ENGLISH);
                break;
        }
        
        // Speak: "Message from [sender]: [message]"
        String fullMessage = "Message from " + sender + ": " + message;
        tts.speak(fullMessage, TextToSpeech.QUEUE_ADD, null, null);
        
        Log.d(TAG, "Speaking: " + fullMessage);
    }

    @Override
    public void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }

    public void setEnabled(boolean enabled) {
        isEnabled = enabled;
        prefs.edit().putBoolean("tts_enabled", enabled).apply();
    }
}
