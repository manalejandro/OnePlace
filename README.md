# OnePlace 📍🌸

> **"A place, where flowers are born"**

OnePlace is a modern Android app that lets you **save your exact GPS position** with a physical address and **navigate back to any saved location** at any time.

![OnePlace Screenshots](picture.png)

---

## ✨ Features

| Feature | Description |
|---|---|
| 📍 **Save Location** | Captures your current GPS coordinates with the nearest physical address using FusedLocationProvider + Geocoder |
| 🗂️ **Location History** | Browse all saved locations sorted by newest first |
| 🗺️ **Navigate** | Opens Google Maps with turn-by-turn navigation to any saved location |
| 🔊 **Sound Effects** | Plays a tone when saving a location and when starting navigation |
| 🌐 **Multi-language** | English · Español · 中文 — selectable from Settings |
| 🌙 **Dark Mode** | Automatic dark/light theme based on system settings |
| ↩️ **Safe Back Navigation** | Exit confirmation dialog on Home screen |

---

## 📱 Screens

- **Home** — Save your current location with an optional label
- **History** — Full list of saved locations with delete option
- **Detail** — Full details of a location + Navigate button
- **Settings** — Language selector and sound toggle

---

## 🏗️ Architecture

```
MVVM + Repository + Room
├── data/
│   ├── local/entity/       → Room entities
│   ├── local/dao/          → DAOs
│   ├── local/database/     → AppDatabase singleton
│   └── repository/         → LocationRepository
├── utils/
│   ├── LocationUtils       → FusedLocation + Geocoder wrapper
│   ├── SoundManager        → ToneGenerator sounds
│   ├── PreferencesManager  → SharedPreferences (language, sound)
│   └── LanguageUtils       → Runtime locale switching
├── ui/
│   ├── viewmodel/          → HomeViewModel, HistoryViewModel, SettingsViewModel
│   ├── navigation/         → NavGraph + Screen sealed class
│   ├── screens/            → HomeScreen, HistoryScreen, DetailScreen, SettingsScreen
│   └── theme/              → Material3 emerald green palette
└── MainActivity            → AppCompatActivity with attachBaseContext locale
```

---

## 🛠️ Tech Stack

- **Kotlin** 2.2.10
- **Jetpack Compose** (Material3)
- **Navigation Compose** 2.8.9
- **Room** 2.7.1 + KSP 2.2.10-2.0.2
- **FusedLocationProvider** (play-services-location 21.3.0)
- **Geocoder** (Android SDK)
- **ToneGenerator** (sound effects — no audio files needed)
- **SharedPreferences** (settings)
- **AppCompatActivity** (runtime locale support)

---

## 🚀 Build & Run

### Requirements
- Android Studio Meerkat or newer
- Android SDK 36
- minSdk 24 (Android 7.0+)
- Google Play Services installed on device/emulator

### Steps
```bash
git clone <repo-url>
cd OnePlace
./gradlew assembleDebug
```

Or open in Android Studio and press **Run ▶**.

### Permissions required
- `ACCESS_FINE_LOCATION`
- `ACCESS_COARSE_LOCATION`

---

## 🌐 Supported Languages

| Code | Language |
|------|----------|
| `en` | English  |
| `es` | Español  |
| `zh` | 中文     |

The slogan in all languages:
- 🇬🇧 *"A place, where flowers are born"*
- 🇪🇸 *"Un lugar, donde nacen las flores"*
- 🇨🇳 *"一个地方，鲜花盛开"*

---

## 📄 License

MIT © 2026 manalejandro

