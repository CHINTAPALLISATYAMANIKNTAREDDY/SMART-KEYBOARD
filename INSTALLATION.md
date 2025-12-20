# 📱 Installation & Setup Guide

## 🎯 Quick Start (3 Steps!)

### **Option A: Install Pre-Built APK** (Easiest)

1. **Transfer APK to Phone**
   - Copy `app-debug.apk` to your Android phone
   - Or email it to yourself

2. **Install APK**
   - Open the APK file on your phone
   - Tap "Install"
   - Allow "Install from Unknown Sources" if prompted

3. **Enable & Select Keyboard**
   - Open "Smart Keyboard" app
   - Tap "Enable Smart Keyboard" → Toggle it ON
   - Tap "Select Keyboard" → Choose "Smart AI Keyboard"
   - Done! 🎉

---

### **Option B: Build from Source** (For Developers)

#### **Prerequisites:**
```bash
✅ Android Studio (2022.2.1 or newer)
✅ JDK 11 or higher
✅ Android SDK (API 24+)
```

#### **Build Steps:**

1. **Clone/Download Project**
   ```bash
   cd SmartKeyboard-Android
   ```

2. **Open in Android Studio**
   - File → Open → Select `SmartKeyboard-Android` folder
   - Wait for Gradle sync

3. **Build APK**
   
   **Method 1: Android Studio**
   - Click `Build` → `Build Bundle(s) / APK(s)` → `Build APK(s)`
   - APK will be in: `app/build/outputs/apk/debug/`

   **Method 2: Command Line (Windows)**
   ```bash
   gradlew.bat assembleDebug
   ```

   **Method 2: Command Line (Mac/Linux)**
   ```bash
   ./gradlew assembleDebug
   ```

4. **Install on Device**
   
   **Method 1: Android Studio**
   - Connect device via USB
   - Click green "Run" button ▶️
   - Select your device
   - App installs automatically!

   **Method 2: ADB (USB Debugging)**
   ```bash
   # Enable USB Debugging on phone first
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

---

## 📲 Setting Up the Keyboard

Once installed, follow these steps:

### **Step 1: Open the App**
- Find "Smart Keyboard" in your app drawer
- Open it

### **Step 2: Enable Keyboard**
1. Tap **"Enable Smart Keyboard"** button
2. System Settings will open
3. Find "Smart Keyboard" in the list
4. **Toggle it ON** ✅
5. Confirm when prompted
6. Press back button to return to app

### **Step 3: Select Keyboard**
1. Tap **"Select Keyboard"** button
2. Choose **"Smart AI Keyboard"** from the list
3. Done!

### **Step 4: Test It!**
- Open any app (WhatsApp, Messages, Notes)
- Tap in a text field
- Smart Keyboard should appear! 🎉

---

## ⚙️ Configure Settings (Optional)

1. Open Smart Keyboard app
2. Tap **"Settings"**
3. Configure:
   - ✅ Haptic Feedback (vibration)
   - ✅ Sound Feedback (click sound)
   - ✅ Auto-Translate on Space
   - 🔑 Groq API Key (optional - for better AI)

---

## 🌐 Using the Keyboard

### **Language Switching:**
- Tap 🌐 button on keyboard
- Cycles: English → Telugu → Hindi → English

### **Translation Mode:**
- Tap 🔄 button to enable
- Language indicator shows: "English → తెలుగు 🔄"
- Type a word → Press Space → Auto-translates!
- Example: "hello" + Space = "హలో"

### **Smart Suggestions:**
- Start typing any word
- 3 AI suggestions appear in top bar
- Tap to use instantly!

---

## 🐛 Troubleshooting

### **Keyboard Not Showing?**
✅ **Solution:**
1. Go to Settings → Languages & Input
2. Check "Smart Keyboard" is enabled (ON)
3. Select it as current keyboard
4. Restart the app you're typing in

### **No Suggestions Appearing?**
✅ **Solution:**
1. Check internet connection
2. Type at least 2-3 letters
3. Wait 1-2 seconds for AI
4. Try Settings → Add your own Groq API key

### **Translation Not Working?**
✅ **Solution:**
1. Make sure 🔄 button is activated (blue)
2. Type a complete word
3. Press Space bar
4. Check internet connection

### **Wrong Language Appearing?**
✅ **Solution:**
1. Look at top blue bar - shows current language
2. Tap 🌐 to switch languages
3. Current: English/తెలుగు/हिंदी

---

## 📱 System Requirements

- **Android Version:** 7.0 (API 24) or higher
- **RAM:** 1 GB minimum
- **Storage:** 10 MB
- **Internet:** Required for AI features
- **Permissions:** Internet, Vibrate

---

## 🎓 First Time Using?

### **Try This Tutorial:**

1. **Open WhatsApp** (or any messaging app)
2. **Start a chat**
3. **Type "hello"**
   - See 3 AI suggestions pop up
   - Try tapping one!

4. **Switch to Telugu:**
   - Tap 🌐 button
   - Telugu keyboard appears
   - Type "నమస్కారం"

5. **Try Translation:**
   - Tap 🔄 button (turns blue)
   - Switch back to English (🌐)
   - Type "hello"
   - Press Space
   - Watch it become "హలో"!

---

## ✅ Success Checklist

After installation, verify:

- [ ] App icon visible in app drawer
- [ ] Can open app successfully
- [ ] "Enable Keyboard" opens Settings
- [ ] Smart Keyboard toggle is ON
- [ ] "Select Keyboard" shows Smart AI Keyboard
- [ ] Keyboard appears when typing in WhatsApp
- [ ] Can see all three languages (🌐)
- [ ] Suggestions appear when typing
- [ ] Translation works (🔄 + Space)

---

## 🎉 You're Ready!

Your Smart AI Keyboard is now installed and working system-wide!

Use it in:
- 💬 WhatsApp
- 📱 Messages
- 📝 Notes
- 📧 Email
- 🌐 Browser
- **ANY app with text input!**

---

## 🆘 Need Help?

- Check the [README.md](README.md) for full documentation
- Review code in `/app/src/main/java/`
- Create issue on GitHub

**Happy Typing! 🎊**
