# Smart Keyboard - AI-Powered Multilingual Android Keyboard

A **system-wide Android keyboard** that works in ALL apps (WhatsApp, Instagram, Messages, etc.) with AI-powered features!

## ✨ Features

### 🌐 **3 Languages**
- **English** - Full QWERTY layout
- **Telugu (తెలుగు)** - Complete Telugu script
- **Hindi (हिंदी)** - Complete Devanagari script

### 🤖 **AI-Powered**
- **Smart Word Suggestions** - Groq AI generates contextual word completions
- **Real-Time Translation** - Translate as you type with toggle button
- **Auto-Translate Mode** - Press space to auto-translate words

### ⌨️ **Professional Features**
- Works in **ALL Android apps** (system-wide keyboard)
- Haptic feedback on key press
- Sound feedback
- Key preview popup
- Suggestion bar with 3 AI-generated suggestions
- Language switcher (🌐 button)
- Translation toggle (🔄 button)

## 📱 How to Build & Install

### **Prerequisites:**
- Android Studio (Arctic Fox or newer)
- JDK 11 or higher
- Android device/emulator (API 24+, Android 7.0+)

### **Build Steps:**

1. **Open Project**
   ```bash
   cd SmartKeyboard-Android
   ```
   - Open in Android Studio
   - Wait for Gradle sync to complete

2. **Build APK**
   - Click `Build` → `Build Bundle(s) / APK(s)` → `Build APK(s)`
   - Or run: `./gradlew assembleDebug` (Windows: `gradlew.bat assembleDebug`)
   - APK will be in: `app/build/outputs/apk/debug/app-debug.apk`

3. **Install on Device**
   - Connect Android device via USB (enable USB debugging)
   - Click Run button in Android Studio
   - Or: `adb install app/build/outputs/apk/debug/app-debug.apk`

## 🚀 How to Use

### **Step 1: Enable the Keyboard**
1. Open the Smart Keyboard app
2. Tap "Enable Smart Keyboard"
3. In system settings, toggle ON "Smart Keyboard"

### **Step 2: Select the Keyboard**
1. Tap "Select Keyboard" in the app
2. Choose "Smart AI Keyboard" from the list

### **Step 3: Start Typing!**
- Open any app (WhatsApp, Messages, Notes, etc.)
- Tap on a text field
- The Smart Keyboard will appear!

## ⌨️ Keyboard Controls

| Button | Function |
|--------|----------|
| 🌐 | Switch between English → Telugu → Hindi |
| 🔄 | Toggle translation mode ON/OFF |
| Space | Type space (or translate if in translate mode) |
| ⇧ | Shift (uppercase) |
| ⌫ | Backspace |
| ↵ | Enter/Return |

## 🤖 AI Features Usage

### **Smart Suggestions:**
- Start typing a word
- 3 AI-generated suggestions appear in the top bar
- Tap any suggestion to use it

### **Translation Mode:**
1. Tap the 🔄 button (language indicator shows: "English → తెలుగు 🔄")
2. Type in one language
3. Press **Space** to translate the word
4. The translated word appears automatically!

Example:
- Type "hello" → Press Space → "హలో" appears!
- Type "నమస్కారం" → Press Space → "hello" appears!

## ⚙️ Settings

Tap "Settings" in the main app to configure:

- **Haptic Feedback** - Vibration on key press
- **Sound Feedback** - Click sound on key press  
- **Auto-Translate on Space** - Automatically translate words when pressing space
- **Groq API Key** - Add your own Groq AI API key (optional)
  - Get free key from: https://console.groq.com/

## 🔧 Technical Details

### **Architecture:**
- **Service**: `SmartKeyboardService` - Main InputMethodService
- **AI Helper**: `GroqAIHelper` - Handles Groq API calls
- **Layouts**: English, Telugu, Hindi keyboard XML definitions

### **API Integration:**
- **Groq AI API** - `mixtral-8x7b-32768` model
- **Suggestions** - 3 contextual word completions
- **Translation** - Real-time language translation

### **Dependencies:**
```gradle
- androidx.appcompat:appcompat:1.6.1
- com.google.android.material:material:1.11.0
- com.google.code.gson:gson:2.10.1
- com.squareup.okhttp3:okhttp:4.12.0
```

## 📂 Project Structure

```
SmartKeyboard-Android/
├── app/
│   ├── src/main/
│   │   ├── java/com/smartkeyboard/ime/
│   │   │   ├── MainActivity.java          # Setup UI
│   │   │   ├── SmartKeyboardService.java  # Main keyboard service
│   │   │   ├── SettingsActivity.java      # Settings screen
│   │   │   └── GroqAIHelper.java          # AI integration
│   │   ├── res/
│   │   │   ├── layout/                    # UI layouts
│   │   │   ├── xml/                       # Keyboard definitions
│   │   │   ├── drawable/                  # Graphics
│   │   │   └── values/                    # Strings, colors, themes
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
└── settings.gradle
```

## 🐛 Troubleshooting

**Keyboard not showing?**
- Make sure you enabled it in Settings
- Select it as active keyboard
- Restart the app you're typing in

**No AI suggestions?**
- Check internet connection
- Verify Groq API key (if using custom key)
- Wait a moment - AI takes 1-2 seconds

**Wrong language?**
- Tap the 🌐 button to cycle through languages
- Current language shown in blue bar at top

## 📜 License

MIT License - Free to use and modify!

## 🙏 Credits

- **Groq AI** - For amazing AI API
- **Material Design** - For UI components
- **OkHttp** - For HTTP requests

---

## 📞 Support

Questions? Issues? Create an issue on GitHub!

**Built with ❤️ for multilingual typing!**
