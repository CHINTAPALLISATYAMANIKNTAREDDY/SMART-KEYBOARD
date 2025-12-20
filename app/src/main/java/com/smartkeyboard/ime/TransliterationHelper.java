package com.smartkeyboard.ime;

import java.util.HashMap;
import java.util.Map;

public class TransliterationHelper {
    
    // Telugu to English transliteration map
    private static final Map<Character, String> TELUGU_TO_ENGLISH = new HashMap<>();
    
    // Hindi to English transliteration map
    private static final Map<Character, String> HINDI_TO_ENGLISH = new HashMap<>();
    
    static {
        // Telugu vowels
        TELUGU_TO_ENGLISH.put('అ', "a");
        TELUGU_TO_ENGLISH.put('ఆ', "aa");
        TELUGU_TO_ENGLISH.put('ఇ', "i");
        TELUGU_TO_ENGLISH.put('ఈ', "ee");
        TELUGU_TO_ENGLISH.put('ఉ', "u");
        TELUGU_TO_ENGLISH.put('ఊ', "oo");
        TELUGU_TO_ENGLISH.put('ఋ', "ru");
        TELUGU_TO_ENGLISH.put('ఎ', "e");
        TELUGU_TO_ENGLISH.put('ఏ', "e");
        TELUGU_TO_ENGLISH.put('ఐ', "ai");
        TELUGU_TO_ENGLISH.put('ఒ', "o");
        TELUGU_TO_ENGLISH.put('ఓ', "o");
        TELUGU_TO_ENGLISH.put('ఔ', "au");
        
        // Telugu consonants
        TELUGU_TO_ENGLISH.put('క', "ka");
        TELUGU_TO_ENGLISH.put('ఖ', "kha");
        TELUGU_TO_ENGLISH.put('గ', "ga");
        TELUGU_TO_ENGLISH.put('ఘ', "gha");
        TELUGU_TO_ENGLISH.put('చ', "cha");
        TELUGU_TO_ENGLISH.put('ఛ', "chha");
        TELUGU_TO_ENGLISH.put('జ', "ja");
        TELUGU_TO_ENGLISH.put('ఝ', "jha");
        TELUGU_TO_ENGLISH.put('ట', "ta");
        TELUGU_TO_ENGLISH.put('ఠ', "tha");
        TELUGU_TO_ENGLISH.put('డ', "da");
        TELUGU_TO_ENGLISH.put('ఢ', "dha");
        TELUGU_TO_ENGLISH.put('త', "tha");
        TELUGU_TO_ENGLISH.put('థ', "thha");
        TELUGU_TO_ENGLISH.put('ద', "dha");
        TELUGU_TO_ENGLISH.put('ధ', "dhha");
        TELUGU_TO_ENGLISH.put('న', "na");
        TELUGU_TO_ENGLISH.put('ప', "pa");
        TELUGU_TO_ENGLISH.put('ఫ', "pha");
        TELUGU_TO_ENGLISH.put('బ', "ba");
        TELUGU_TO_ENGLISH.put('భ', "bha");
        TELUGU_TO_ENGLISH.put('మ', "ma");
        TELUGU_TO_ENGLISH.put('య', "ya");
        TELUGU_TO_ENGLISH.put('ర', "ra");
        TELUGU_TO_ENGLISH.put('ల', "la");
        TELUGU_TO_ENGLISH.put('వ', "va");
        TELUGU_TO_ENGLISH.put('శ', "sha");
        TELUGU_TO_ENGLISH.put('ష', "sha");
        TELUGU_TO_ENGLISH.put('స', "sa");
        TELUGU_TO_ENGLISH.put('హ', "ha");
        TELUGU_TO_ENGLISH.put('ం', "m");
        TELUGU_TO_ENGLISH.put('ః', "h");
        
        // Hindi vowels
        HINDI_TO_ENGLISH.put('अ', "a");
        HINDI_TO_ENGLISH.put('आ', "aa");
        HINDI_TO_ENGLISH.put('इ', "i");
        HINDI_TO_ENGLISH.put('ई', "ee");
        HINDI_TO_ENGLISH.put('उ', "u");
        HINDI_TO_ENGLISH.put('ऊ', "oo");
        HINDI_TO_ENGLISH.put('ऋ', "ri");
        HINDI_TO_ENGLISH.put('ए', "e");
        HINDI_TO_ENGLISH.put('ऐ', "ai");
        HINDI_TO_ENGLISH.put('ओ', "o");
        HINDI_TO_ENGLISH.put('औ', "au");
        
        // Hindi consonants
        HINDI_TO_ENGLISH.put('क', "ka");
        HINDI_TO_ENGLISH.put('ख', "kha");
        HINDI_TO_ENGLISH.put('ग', "ga");
        HINDI_TO_ENGLISH.put('घ', "gha");
        HINDI_TO_ENGLISH.put('च', "cha");
        HINDI_TO_ENGLISH.put('छ', "chha");
        HINDI_TO_ENGLISH.put('ज', "ja");
        HINDI_TO_ENGLISH.put('झ', "jha");
        HINDI_TO_ENGLISH.put('ञ', "nya");
        HINDI_TO_ENGLISH.put('ट', "ta");
        HINDI_TO_ENGLISH.put('ठ', "tha");
        HINDI_TO_ENGLISH.put('ड', "da");
        HINDI_TO_ENGLISH.put('ढ', "dha");
        HINDI_TO_ENGLISH.put('ण', "na");
        HINDI_TO_ENGLISH.put('त', "ta");
        HINDI_TO_ENGLISH.put('थ', "tha");
        HINDI_TO_ENGLISH.put('द', "da");
        HINDI_TO_ENGLISH.put('ध', "dha");
        HINDI_TO_ENGLISH.put('न', "na");
        HINDI_TO_ENGLISH.put('प', "pa");
        HINDI_TO_ENGLISH.put('फ', "pha");
        HINDI_TO_ENGLISH.put('ब', "ba");
        HINDI_TO_ENGLISH.put('भ', "bha");
        HINDI_TO_ENGLISH.put('म', "ma");
        HINDI_TO_ENGLISH.put('य', "ya");
        HINDI_TO_ENGLISH.put('र', "ra");
        HINDI_TO_ENGLISH.put('ल', "la");
        HINDI_TO_ENGLISH.put('व', "va");
        HINDI_TO_ENGLISH.put('श', "sha");
        HINDI_TO_ENGLISH.put('ष', "sha");
        HINDI_TO_ENGLISH.put('स', "sa");
        HINDI_TO_ENGLISH.put('ह', "ha");
        HINDI_TO_ENGLISH.put('ं', "n");
        HINDI_TO_ENGLISH.put('ः', "h");
    }

    public static String teluguToEnglish(String teluguText) {
        if (teluguText == null || teluguText.isEmpty()) return "";
        
        StringBuilder result = new StringBuilder();
        for (char c : teluguText.toCharArray()) {
            String transliteration = TELUGU_TO_ENGLISH.get(c);
            if (transliteration != null) {
                result.append(transliteration);
            } else if (Character.isWhitespace(c) || c == '.' || c == ',' || c == '!' || c == '?') {
                result.append(c);
            } else {
                result.append(c); // Keep unknown characters as is
            }
        }
        return result.toString();
    }

    public static String hindiToEnglish(String hindiText) {
        if (hindiText == null || hindiText.isEmpty()) return "";
        
        StringBuilder result = new StringBuilder();
        for (char c : hindiText.toCharArray()) {
            String transliteration = HINDI_TO_ENGLISH.get(c);
            if (transliteration != null) {
                result.append(transliteration);
            } else if (Character.isWhitespace(c) || c == '.' || c == ',' || c == '!' || c == '?') {
                result.append(c);
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static String transliterate(String text, String language) {
        switch (language) {
            case "te":
                return teluguToEnglish(text);
            case "hi":
                return hindiToEnglish(text);
            default:
                return text;
        }
    }
}
