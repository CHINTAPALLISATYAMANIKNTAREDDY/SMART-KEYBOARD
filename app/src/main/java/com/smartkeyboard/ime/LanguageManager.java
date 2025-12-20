package com.smartkeyboard.ime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LanguageManager {
    
    public static class Language {
        public String code;
        public String name;
        public String nativeName;
        public boolean hasKeyboard;
        
        public Language(String code, String name, String nativeName, boolean hasKeyboard) {
            this.code = code;
            this.name = name;
            this.nativeName = nativeName;
            this.hasKeyboard = hasKeyboard;
        }
    }
    
    private static final List<Language> SUPPORTED_LANGUAGES = new ArrayList<>();
    
    static {
        // Languages with keyboards
        SUPPORTED_LANGUAGES.add(new Language("en", "English", "English", true));
        SUPPORTED_LANGUAGES.add(new Language("te", "Telugu", "తెలుగు", true));
        SUPPORTED_LANGUAGES.add(new Language("hi", "Hindi", "हिंदी", true));
        
        // AI Translation supported languages (no keyboard, but AI can translate)
        SUPPORTED_LANGUAGES.add(new Language("es", "Spanish", "Español", false));
        SUPPORTED_LANGUAGES.add(new Language("fr", "French", "Français", false));
        SUPPORTED_LANGUAGES.add(new Language("de", "German", "Deutsch", false));
        SUPPORTED_LANGUAGES.add(new Language("it", "Italian", "Italiano", false));
        SUPPORTED_LANGUAGES.add(new Language("pt", "Portuguese", "Português", false));
        SUPPORTED_LANGUAGES.add(new Language("ru", "Russian", "Русский", false));
        SUPPORTED_LANGUAGES.add(new Language("ja", "Japanese", "日本語", false));
        SUPPORTED_LANGUAGES.add(new Language("ko", "Korean", "한국어", false));
        SUPPORTED_LANGUAGES.add(new Language("zh", "Chinese", "中文", false));
        SUPPORTED_LANGUAGES.add(new Language("ar", "Arabic", "العربية", false));
        SUPPORTED_LANGUAGES.add(new Language("bn", "Bengali", "বাংলা", false));
        SUPPORTED_LANGUAGES.add(new Language("pa", "Punjabi", "ਪੰਜਾਬੀ", false));
        SUPPORTED_LANGUAGES.add(new Language("mr", "Marathi", "मराठी", false));
        SUPPORTED_LANGUAGES.add(new Language("ta", "Tamil", "தமிழ்", false));
        SUPPORTED_LANGUAGES.add(new Language("ur", "Urdu", "اردو", false));
        SUPPORTED_LANGUAGES.add(new Language("gu", "Gujarati", "ગુજરાતી", false));
        SUPPORTED_LANGUAGES.add(new Language("kn", "Kannada", "ಕನ್ನಡ", false));
        SUPPORTED_LANGUAGES.add(new Language("ml", "Malayalam", "മലയാളം", false));
        SUPPORTED_LANGUAGES.add(new Language("or", "Odia", "ଓଡ଼ିଆ", false));
        SUPPORTED_LANGUAGES.add(new Language("ne", "Nepali", "नेपाली", false));
        SUPPORTED_LANGUAGES.add(new Language("si", "Sinhala", "සිංහල", false));
        SUPPORTED_LANGUAGES.add(new Language("th", "Thai", "ไทย", false));
        SUPPORTED_LANGUAGES.add(new Language("vi", "Vietnamese", "Tiếng Việt", false));
        SUPPORTED_LANGUAGES.add(new Language("id", "Indonesian", "Bahasa Indonesia", false));
        SUPPORTED_LANGUAGES.add(new Language("ms", "Malay", "Bahasa Melayu", false));
        SUPPORTED_LANGUAGES.add(new Language("fil", "Filipino", "Filipino", false));
        SUPPORTED_LANGUAGES.add(new Language("sw", "Swahili", "Kiswahili", false));
        SUPPORTED_LANGUAGES.add(new Language("tr", "Turkish", "Türkçe", false));
        SUPPORTED_LANGUAGES.add(new Language("pl", "Polish", "Polski", false));
        SUPPORTED_LANGUAGES.add(new Language("uk", "Ukrainian", "Українська", false));
        SUPPORTED_LANGUAGES.add(new Language("nl", "Dutch", "Nederlands", false));
        SUPPORTED_LANGUAGES.add(new Language("sv", "Swedish", "Svenska", false));
        SUPPORTED_LANGUAGES.add(new Language("da", "Danish", "Dansk", false));
        SUPPORTED_LANGUAGES.add(new Language("no", "Norwegian", "Norsk", false));
        SUPPORTED_LANGUAGES.add(new Language("fi", "Finnish", "Suomi", false));
        SUPPORTED_LANGUAGES.add(new Language("cs", "Czech", "Čeština", false));
        SUPPORTED_LANGUAGES.add(new Language("hu", "Hungarian", "Magyar", false));
        SUPPORTED_LANGUAGES.add(new Language("ro", "Romanian", "Română", false));
        SUPPORTED_LANGUAGES.add(new Language("el", "Greek", "Ελληνικά", false));
        SUPPORTED_LANGUAGES.add(new Language("he", "Hebrew", "עברית", false));
        SUPPORTED_LANGUAGES.add(new Language("fa", "Persian", "فارسی", false));
        SUPPORTED_LANGUAGES.add(new Language("af", "Afrikaans", "Afrikaans", false));
        SUPPORTED_LANGUAGES.add(new Language("sq", "Albanian", "Shqip", false));
        SUPPORTED_LANGUAGES.add(new Language("am", "Amharic", "አማርኛ", false));
        SUPPORTED_LANGUAGES.add(new Language("hy", "Armenian", "Հայերեն", false));
        SUPPORTED_LANGUAGES.add(new Language("az", "Azerbaijani", "Azərbaycan", false));
        SUPPORTED_LANGUAGES.add(new Language("eu", "Basque", "Euskara", false));
        SUPPORTED_LANGUAGES.add(new Language("be", "Belarusian", "Беларуская", false));
    }
    
    public static List<Language> getAllLanguages() {
        return new ArrayList<>(SUPPORTED_LANGUAGES);
    }
    
    public static List<Language> getKeyboardLanguages() {
        List<Language> keyboardLangs = new ArrayList<>();
        for (Language lang : SUPPORTED_LANGUAGES) {
            if (lang.hasKeyboard) {
                keyboardLangs.add(lang);
            }
        }
        return keyboardLangs;
    }
    
    public static List<Language> getTranslationLanguages() {
        return getAllLanguages();
    }
    
    public static Language getLanguage(String code) {
        for (Language lang : SUPPORTED_LANGUAGES) {
            if (lang.code.equals(code)) {
                return lang;
            }
        }
        return SUPPORTED_LANGUAGES.get(0); // Default to English
    }
    
    public static String getLanguageName(String code) {
        return getLanguage(code).nativeName;
    }
}
