package com.smartkeyboard.ime;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

public class TextShortcutsManager {
    private static final String PREFS_NAME = "text_shortcuts";
    private static final String KEY_SHORTCUTS = "shortcuts";
    
    private Map<String, String> shortcuts;
    private SharedPreferences prefs;
    private Gson gson;

    public TextShortcutsManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
        loadShortcuts();
        
        // Add default shortcuts if empty
        if (shortcuts.isEmpty()) {
            addDefaultShortcuts();
        }
    }

    private void loadShortcuts() {
        String json = prefs.getString(KEY_SHORTCUTS, "{}");
        Type type = new TypeToken<HashMap<String, String>>(){}.getType();
        shortcuts = gson.fromJson(json, type);
        if (shortcuts == null) {
            shortcuts = new HashMap<>();
        }
    }

    private void saveShortcuts() {
        String json = gson.toJson(shortcuts);
        prefs.edit().putString(KEY_SHORTCUTS, json).apply();
    }

    private void addDefaultShortcuts() {
        // English shortcuts
        shortcuts.put("omw", "On my way!");
        shortcuts.put("brb", "Be right back");
        shortcuts.put("gtg", "Got to go");
        shortcuts.put("ty", "Thank you");
        shortcuts.put("np", "No problem");
        shortcuts.put("wbu", "What about you?");
        shortcuts.put("idk", "I don't know");
        shortcuts.put("btw", "By the way");
        shortcuts.put("lol", "😂");
        shortcuts.put("gm", "Good morning!");
        shortcuts.put("gn", "Good night!");
        
        // Telugu shortcuts
        shortcuts.put("nms", "నమస్కారం");
        shortcuts.put("ela", "ఎలా ఉన్నారు?");
        shortcuts.put("bagundi", "బాగుంది");
        
        // Hindi shortcuts
        shortcuts.put("nms", "नमस्ते");
        shortcuts.put("kh", "कैसे हो?");
        shortcuts.put("thk", "ठीक हूं");
        
        saveShortcuts();
    }

    public String expandShortcut(String shortcut) {
        String expanded = shortcuts.get(shortcut.toLowerCase());
        return expanded != null ? expanded : null;
    }

    public void addShortcut(String shortcut, String expansion) {
        shortcuts.put(shortcut.toLowerCase(), expansion);
        saveShortcuts();
    }

    public void removeShortcut(String shortcut) {
        shortcuts.remove(shortcut.toLowerCase());
        saveShortcuts();
    }

    public Map<String, String> getAllShortcuts() {
        return new HashMap<>(shortcuts);
    }

    public boolean hasShortcut(String shortcut) {
        return shortcuts.containsKey(shortcut.toLowerCase());
    }
}
