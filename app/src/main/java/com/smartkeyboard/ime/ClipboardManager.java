package com.smartkeyboard.ime;

import android.content.ClipData;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;

public class ClipboardManager {
    private static final int MAX_HISTORY = 10;
    private List<String> clipboardHistory;
    private android.content.ClipboardManager systemClipboard;

    public ClipboardManager(Context context) {
        clipboardHistory = new ArrayList<>();
        systemClipboard = (android.content.ClipboardManager) 
            context.getSystemService(Context.CLIPBOARD_SERVICE);
    }

    public void addToHistory(String text) {
        if (text == null || text.isEmpty()) return;
        
        // Remove if already exists
        clipboardHistory.remove(text);
        
        // Add to beginning
        clipboardHistory.add(0, text);
        
        // Keep only last MAX_HISTORY items
        if (clipboardHistory.size() > MAX_HISTORY) {
            clipboardHistory.remove(clipboardHistory.size() - 1);
        }
    }

    public void copyToClipboard(String text) {
        if (text == null || text.isEmpty()) return;
        
        ClipData clip = ClipData.newPlainText("smart_keyboard", text);
        systemClipboard.setPrimaryClip(clip);
        addToHistory(text);
    }

    public String getFromClipboard() {
        if (!systemClipboard.hasPrimaryClip()) return "";
        
        ClipData.Item item = systemClipboard.getPrimaryClip().getItemAt(0);
        if (item != null && item.getText() != null) {
            return item.getText().toString();
        }
        return "";
    }

    public List<String> getHistory() {
        return new ArrayList<>(clipboardHistory);
    }

    public void clearHistory() {
        clipboardHistory.clear();
    }
}
