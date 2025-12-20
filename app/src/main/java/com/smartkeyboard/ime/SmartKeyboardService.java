package com.smartkeyboard.ime;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.inputmethodservice.InputMethodService;
import android.inputmethodservice.Keyboard;
import android.inputmethodservice.KeyboardView;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class SmartKeyboardService extends InputMethodService 
        implements KeyboardView.OnKeyboardActionListener {

    private KeyboardView keyboardView;
    private Keyboard currentKeyboard;
    
    private Keyboard englishKeyboard;
    private Keyboard teluguKeyboard;
    private Keyboard hindiKeyboard;
    
    private String currentLanguage = "en";
    private StringBuilder currentWord = new StringBuilder();
    
    private LinearLayout suggestionBar;
    private TextView suggestion1, suggestion2, suggestion3;
    private TextView languageIndicator;
    
    private GroqAIHelper aiHelper;
    private AIChatbotHelper chatbotHelper;
    private Handler mainHandler;
    private ClipboardManager clipboardManager;
    private TextShortcutsManager shortcutsManager;
    private SpeechRecognizer speechRecognizer;
    private SharedPreferences prefs;
    
    // AI Toolbar UI
    private LinearLayout aiToolbar;
    private android.widget.Switch autoSendSwitch;
    private boolean isAutoSendEnabled = false;
    
    private boolean isTranslateMode = false;
    private boolean isTransliterationMode = false;
    private boolean isDarkTheme = false;
    private String targetLanguage = "te";

    @Override
    public View onCreateInputView() {
        try {
            View keyboardLayout = getLayoutInflater().inflate(R.layout.keyboard_layout, null);
            
            keyboardView = keyboardLayout.findViewById(R.id.keyboard);
            suggestionBar = keyboardLayout.findViewById(R.id.suggestionBar);
            suggestion1 = keyboardLayout.findViewById(R.id.suggestion1);
            suggestion2 = keyboardLayout.findViewById(R.id.suggestion2);
            suggestion3 = keyboardLayout.findViewById(R.id.suggestion3);
            languageIndicator = keyboardLayout.findViewById(R.id.languageIndicator);
            
            // Initialize keyboards
            englishKeyboard = new Keyboard(this, R.xml.keyboard_english);
            teluguKeyboard = new Keyboard(this, R.xml.keyboard_telugu);
            hindiKeyboard = new Keyboard(this, R.xml.keyboard_hindi);
            
            currentKeyboard = englishKeyboard;
            keyboardView.setKeyboard(currentKeyboard);
            keyboardView.setOnKeyboardActionListener(this);
            
            aiHelper = new GroqAIHelper();
            chatbotHelper = new AIChatbotHelper();
            mainHandler = new Handler(Looper.getMainLooper());
            clipboardManager = new ClipboardManager(this);
            shortcutsManager = new TextShortcutsManager(this);
            prefs = getSharedPreferences("keyboard_settings", MODE_PRIVATE);
            
            // Load preferences
            isDarkTheme = prefs.getBoolean("dark_theme", false);
            isAutoSendEnabled = prefs.getBoolean("auto_send", false);
            applyTheme(keyboardLayout);
            
            // Setup AI Toolbar
            aiToolbar = keyboardLayout.findViewById(R.id.aiToolbar);
            autoSendSwitch = keyboardLayout.findViewById(R.id.autoSendSwitch);
            setupAIToolbar();
            
            // Setup Settings Button
            View btnSettings = keyboardLayout.findViewById(R.id.btnSettings);
            if (btnSettings != null) {
                btnSettings.setOnClickListener(v -> {
                    Intent intent = new Intent(this, SettingsActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                });
            }
            
            setupSuggestionBar();
            updateLanguageIndicator();
            initializeSpeechRecognizer();
            
            return keyboardLayout;
        } catch (Exception e) {
            e.printStackTrace();
            // Return minimal working keyboard on error
            return createFallbackKeyboard();
        }
    }
    
    private View createFallbackKeyboard() {
        View keyboardLayout = getLayoutInflater().inflate(R.layout.keyboard_layout, null);
        keyboardView = keyboardLayout.findViewById(R.id.keyboard);
        englishKeyboard = new Keyboard(this, R.xml.keyboard_english);
        keyboardView.setKeyboard(englishKeyboard);
        keyboardView.setOnKeyboardActionListener(this);
        return keyboardLayout;
    }

    private void setupSuggestionBar() {
        if (suggestion1 != null) suggestion1.setOnClickListener(v -> insertSuggestion(suggestion1.getText().toString()));
        if (suggestion2 != null) suggestion2.setOnClickListener(v -> insertSuggestion(suggestion2.getText().toString()));
        if (suggestion3 != null) suggestion3.setOnClickListener(v -> insertSuggestion(suggestion3.getText().toString()));
    }

    private void insertSuggestion(String text) {
        if (TextUtils.isEmpty(text)) return;
        
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) {
            // Delete current word
            ic.deleteSurroundingText(currentWord.length(), 0);
            // Insert suggestion
            ic.commitText(text + " ", 1);
            currentWord.setLength(0);
            clearSuggestions();
        }
    }

    @Override
    public void onPress(int primaryCode) {
        // Haptic feedback
        keyboardView.performHapticFeedback(1);
    }

    @Override
    public void onRelease(int primaryCode) {
    }

    @Override
    public void onKey(int primaryCode, int[] keyCodes) {
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) return;

        playClick(primaryCode);

        switch (primaryCode) {
            case Keyboard.KEYCODE_DELETE:
                handleBackspace(ic);
                break;
            case Keyboard.KEYCODE_SHIFT:
                handleShift();
                break;
            case Keyboard.KEYCODE_DONE:
                ic.sendKeyEvent(new KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_ENTER));
                break;
            case -10: // Language switch
                switchLanguage();
                break;
            case -11: // Translate toggle
                toggleTranslateMode();
                break;
            case -12: // Clipboard
                showClipboardPopup();
                break;
            case -15: // Voice input
                startVoiceInput();
                break;
            default:
                handleCharacter(primaryCode, ic);
                break;
        }
    }

    private void handleCharacter(int primaryCode, InputConnection ic) {
        char code = (char) primaryCode;
        String text = String.valueOf(code);
        
        ic.commitText(text, 1);
        currentWord.append(text);
        
        // Get suggestions after typing
        if (currentWord.length() > 1) {
            getSuggestions();
        }
    }

    private void handleSpace(InputConnection ic) {
        String word = currentWord.toString().trim();
        
        // Check for text shortcuts
        String expansion = shortcutsManager.expandShortcut(word);
        if (expansion != null) {
            ic.deleteSurroundingText(word.length(), 0);
            ic.commitText(expansion + " ", 1);
            currentWord.setLength(0);
            clearSuggestions();
            return;
        }
        
        if (isTransliterationMode && currentWord.length() > 0) {
            // Transliterate to English
            String transliterated = TransliterationHelper.transliterate(word, currentLanguage);
            ic.deleteSurroundingText(word.length(), 0);
            ic.commitText(transliterated + " ", 1);
        } else if (isTranslateMode && currentWord.length() > 0) {
            // Translate current word
            translateWord(word);
        } else {
            ic.commitText(" ", 1);
        }
        currentWord.setLength(0);
        clearSuggestions();
    }

    private void handleBackspace(InputConnection ic) {
        CharSequence selectedText = ic.getSelectedText(0);
        if (TextUtils.isEmpty(selectedText)) {
            ic.deleteSurroundingText(1, 0);
            if (currentWord.length() > 0) {
                currentWord.deleteCharAt(currentWord.length() - 1);
            }
        } else {
            ic.commitText("", 1);
        }
        
        if (currentWord.length() > 1) {
            getSuggestions();
        } else {
            clearSuggestions();
        }
    }

    private void handleShift() {
        if (keyboardView == null || currentKeyboard == null) return;
        currentKeyboard.setShifted(!currentKeyboard.isShifted());
        keyboardView.invalidateAllKeys();
    }

    private void switchLanguage() {
        switch (currentLanguage) {
            case "en":
                currentLanguage = "te";
                currentKeyboard = teluguKeyboard;
                targetLanguage = "en";
                break;
            case "te":
                currentLanguage = "hi";
                currentKeyboard = hindiKeyboard;
                targetLanguage = "en";
                break;
            case "hi":
                currentLanguage = "en";
                currentKeyboard = englishKeyboard;
                targetLanguage = "te";
                break;
        }
        
        keyboardView.setKeyboard(currentKeyboard);
        updateLanguageIndicator();
        clearSuggestions();
        currentWord.setLength(0);
    }

    private void toggleTranslateMode() {
        isTranslateMode = !isTranslateMode;
        updateLanguageIndicator();
    }

    private void updateLanguageIndicator() {
        if (languageIndicator == null) return;
        
        String langName = currentLanguage.equals("en") ? "English" : 
                         currentLanguage.equals("te") ? "తెలుగు" : "हिंदी";
        
        if (isTransliterationMode) {
            languageIndicator.setText(langName + " → English ✍️");
        } else if (isTranslateMode) {
            String targetName = targetLanguage.equals("en") ? "English" : 
                               targetLanguage.equals("te") ? "తెలుగు" : "हिंदी";
            languageIndicator.setText(langName + " → " + targetName + " 🔄");
        } else {
            languageIndicator.setText(langName);
        }
    }

    private void getSuggestions() {
        String word = currentWord.toString();
        
        // Use AI to get suggestions
        new Thread(() -> {
            List<String> suggestions = aiHelper.getSuggestions(word, currentLanguage);
            
            mainHandler.post(() -> {
                if (suggestion1 != null && suggestions.size() > 0) suggestion1.setText(suggestions.get(0));
                if (suggestion2 != null && suggestions.size() > 1) suggestion2.setText(suggestions.get(1));
                if (suggestion3 != null && suggestions.size() > 2) suggestion3.setText(suggestions.get(2));
            });
        }).start();
    }

    private void translateWord(String word) {
        new Thread(() -> {
            String translated = aiHelper.translate(word, currentLanguage, targetLanguage);
            
            mainHandler.post(() -> {
                InputConnection ic = getCurrentInputConnection();
                if (ic != null) {
                    ic.deleteSurroundingText(word.length(), 0);
                    ic.commitText(translated + " ", 1);
                }
            });
        }).start();
    }

    private void clearSuggestions() {
        if (suggestion1 != null) suggestion1.setText("");
        if (suggestion2 != null) suggestion2.setText("");
        if (suggestion3 != null) suggestion3.setText("");
    }

    private void playClick(int keyCode) {
        AudioManager am = (AudioManager) getSystemService(AUDIO_SERVICE);
        if (am != null) {
            am.playSoundEffect(AudioManager.FX_KEYPRESS_STANDARD, -1);
        }
    }

    @Override
    public void onText(CharSequence text) {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) {
            ic.commitText(text, 1);
        }
    }

    @Override
    public void swipeLeft() {
    }

    @Override
    public void swipeRight() {
    }

    @Override
    public void swipeUp() {
    }

    @Override
    public void swipeDown() {
    }
    
    // ==================== NEW FEATURES ====================
    
    private void applyTheme(View keyboardLayout) {
        int bgColor = isDarkTheme ? 
            getResources().getColor(R.color.dark_background) : 
            getResources().getColor(R.color.background);
        
        int suggestionBg = isDarkTheme ? 
            getResources().getColor(R.color.dark_suggestion_bg) : 
            getResources().getColor(R.color.suggestion_bg);
            
        keyboardLayout.setBackgroundColor(bgColor);
        suggestionBar.setBackgroundColor(suggestionBg);
    }
    
    private void showClipboardPopup() {
        List<String> history = clipboardManager.getHistory();
        
        if (history.isEmpty()) {
            return;
        }
        
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("📋 Clipboard History");
        
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this, 
            android.R.layout.simple_list_item_1, 
            history
        );
        
        builder.setAdapter(adapter, (dialog, which) -> {
            String text = history.get(which);
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) {
                ic.commitText(text, 1);
            }
        });
        
        builder.setNegativeButton("Close", null);
        AlertDialog dialog = builder.create();
        dialog.getWindow().setType(android.view.WindowManager.LayoutParams.TYPE_APPLICATION_ATTACHED_DIALOG);
        dialog.show();
    }
    
    private void initializeSpeechRecognizer() {
        if (!SpeechRecognizer.isRecognitionAvailable(this)) {
            return;
        }
        
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this);
        speechRecognizer.setRecognitionListener(new RecognitionListener() {
            @Override
            public void onReadyForSpeech(Bundle params) {}
            
            @Override
            public void onBeginningOfSpeech() {}
            
            @Override
            public void onRmsChanged(float rmsdB) {}
            
            @Override
            public void onBufferReceived(byte[] buffer) {}
            
            @Override
            public void onEndOfSpeech() {}
            
            @Override
            public void onError(int error) {}
            
            @Override
            public void onResults(Bundle results) {
                ArrayList<String> matches = results.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
                if (matches != null && !matches.isEmpty()) {
                    String spokenText = matches.get(0);
                    
                    // If transliteration mode and not English, convert to English
                    if (isTransliterationMode && !currentLanguage.equals("en")) {
                        spokenText = TransliterationHelper.transliterate(spokenText, currentLanguage);
                    }
                    
                    InputConnection ic = getCurrentInputConnection();
                    if (ic != null) {
                        ic.commitText(spokenText + " ", 1);
                    }
                }
            }
            
            @Override
            public void onPartialResults(Bundle partialResults) {}
            
            @Override
            public void onEvent(int eventType, Bundle params) {}
        });
    }
    
    private void startVoiceInput() {
        if (speechRecognizer == null) {
            initializeSpeechRecognizer();
            if (speechRecognizer == null) return;
        }
        
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        
        // Set language based on current keyboard
        String locale = "en-US";
        switch (currentLanguage) {
            case "te":
                locale = "te-IN";
                break;
            case "hi":
                locale = "hi-IN";
                break;
        }
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, locale);
        intent.putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1);
        
        speechRecognizer.startListening(intent);
    }
    
    // ==================== AI CHATBOT TOOLBAR ====================
    
    private void setupAIToolbar() {
        // Show/Hide AI Toolbar button
        View btnShowAiToolbar = keyboardView.findViewById(R.id.btnShowAiToolbar);
        if (btnShowAiToolbar != null) {
            btnShowAiToolbar.setOnClickListener(v -> toggleAIToolbar());
        }
        
        // Close AI Toolbar
        if (aiToolbar != null) {
            View closeAiToolbar = aiToolbar.findViewById(R.id.closeAiToolbar);
            if (closeAiToolbar != null) {
                closeAiToolbar.setOnClickListener(v -> aiToolbar.setVisibility(View.GONE));
            }
        }
        
        // Auto-send switch
        if (autoSendSwitch != null) {
            autoSendSwitch.setChecked(isAutoSendEnabled);
            autoSendSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
                isAutoSendEnabled = isChecked;
                prefs.edit().putBoolean("auto_send", isChecked).apply();
            });
        }
        
        // AI Action Buttons
        if (aiToolbar != null) {
            View btnFixGrammar = aiToolbar.findViewById(R.id.btnFixGrammar);
            View btnMakeFormal = aiToolbar.findViewById(R.id.btnMakeFormal);
            View btnMakeCasual = aiToolbar.findViewById(R.id.btnMakeCasual);
            View btnShorten = aiToolbar.findViewById(R.id.btnShorten);
            View btnExpand = aiToolbar.findViewById(R.id.btnExpand);
            View btnContinue = aiToolbar.findViewById(R.id.btnContinue);
            View btnAiTranslate = aiToolbar.findViewById(R.id.btnAiTranslate);
            View btnSmartReply = aiToolbar.findViewById(R.id.btnSmartReply);
            
            if (btnFixGrammar != null) btnFixGrammar.setOnClickListener(v -> processAI("fix_grammar"));
            if (btnMakeFormal != null) btnMakeFormal.setOnClickListener(v -> processAI("formal"));
            if (btnMakeCasual != null) btnMakeCasual.setOnClickListener(v -> processAI("casual"));
            if (btnShorten != null) btnShorten.setOnClickListener(v -> processAI("shorten"));
            if (btnExpand != null) btnExpand.setOnClickListener(v -> processAI("expand"));
            if (btnContinue != null) btnContinue.setOnClickListener(v -> processAI("continue"));
            if (btnAiTranslate != null) btnAiTranslate.setOnClickListener(v -> showTranslateDialog());
            if (btnSmartReply != null) btnSmartReply.setOnClickListener(v -> processAI("reply"));
        }
    }
    
    private void toggleAIToolbar() {
        if (aiToolbar == null) return;
        if (aiToolbar.getVisibility() == View.VISIBLE) {
            aiToolbar.setVisibility(View.GONE);
        } else {
            aiToolbar.setVisibility(View.VISIBLE);
        }
    }
    
    private void processAI(String action) {
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) return;
        
        // Get current text from input field
        CharSequence textBefore = ic.getTextBeforeCursor(500, 0);
        if (TextUtils.isEmpty(textBefore)) {
            return;
        }
        
        String currentText = textBefore.toString();
        
        // Show loading in suggestion bar
        mainHandler.post(() -> {
            if (suggestion1 != null) suggestion1.setText("Processing...");
            if (suggestion2 != null) suggestion2.setText("");
            if (suggestion3 != null) suggestion3.setText("");
        });
        
        // Process in background
        new Thread(() -> {
            String result = null;
            
            switch (action) {
                case "fix_grammar":
                    result = chatbotHelper.fixGrammar(currentText);
                    break;
                case "formal":
                    result = chatbotHelper.makeFormal(currentText);
                    break;
                case "casual":
                    result = chatbotHelper.makeCasual(currentText);
                    break;
                case "shorten":
                    result = chatbotHelper.makeShorten(currentText);
                    break;
                case "expand":
                    result = chatbotHelper.makeExpand(currentText);
                    break;
                case "continue":
                    result = chatbotHelper.continueText(currentText);
                    break;
                case "reply":
                    result = chatbotHelper.generateReply(currentText);
                    break;
            }
            
            if (result != null && !result.isEmpty()) {
                String finalResult = result;
                mainHandler.post(() -> {
                    // Replace text
                    ic.deleteSurroundingText(currentText.length(), 0);
                    ic.commitText(finalResult, 1);
                    
                    // Auto-send if enabled
                    if (isAutoSendEnabled) {
                        ic.performEditorAction(EditorInfo.IME_ACTION_SEND);
                    }
                    
                    clearSuggestions();
                });
            }
        }).start();
    }
    
    private void showTranslateDialog() {
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) return;
        
        CharSequence textBefore = ic.getTextBeforeCursor(500, 0);
        if (TextUtils.isEmpty(textBefore)) return;
        
        String currentText = textBefore.toString();
        
        // Get all languages
        List<LanguageManager.Language> languages = LanguageManager.getTranslationLanguages();
        String[] languageNames = new String[languages.size()];
        for (int i = 0; i < languages.size(); i++) {
            languageNames[i] = languages.get(i).nativeName + " (" + languages.get(i).name + ")";
        }
        
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Translate to...");
        builder.setItems(languageNames, (dialog, which) -> {
            String targetLang = languages.get(which).code;
            translateWithAI(currentText, targetLang);
        });
        
        AlertDialog dialog = builder.create();
        dialog.getWindow().setType(android.view.WindowManager.LayoutParams.TYPE_APPLICATION_ATTACHED_DIALOG);
        dialog.show();
    }
    
    private void translateWithAI(String text, String targetLanguage) {
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) return;
        
        mainHandler.post(() -> {
            if (suggestion1 != null) suggestion1.setText("Translating...");
        });
        
        new Thread(() -> {
            String translated = chatbotHelper.translateTo(text, targetLanguage);
            
            if (translated != null && !translated.isEmpty()) {
                mainHandler.post(() -> {
                    ic.deleteSurroundingText(text.length(), 0);
                    ic.commitText(translated, 1);
                    
                    if (isAutoSendEnabled) {
                        ic.performEditorAction(EditorInfo.IME_ACTION_SEND);
                    }
                    
                    clearSuggestions();
                });
            }
        }).start();
    }
    
    @Override
    public void onDestroy() {
        if (speechRecognizer != null) {
            speechRecognizer.destroy();
        }
        super.onDestroy();
    }
}
