# Knoux Art Studio - Android App

Professional, Offline-First Creative Studio for Photo and Video Editing.

## 🚀 Features
- **Offline-First**: 100% functionality without internet.
- **Photo Editor**: Layers, adjustments (Brightness, Contrast, etc.), and filters.
- **Video Editor**: Timeline-based editing, trimming, and merging using FFmpeg.
- **Local AI**: Background removal and image upscaling using TFLite.
- **Security**: AES-256 encryption for projects and Biometric authentication.
- **RTL Support**: Full Arabic language support.

## 🛠 Tech Stack
- **Language**: Kotlin
- **UI**: Jetpack Compose
- **Database**: Room
- **DI**: Koin
- **Media**: CameraX, Media3 (ExoPlayer), FFmpegKit
- **AI**: TensorFlow Lite
- **Security**: Android Security Crypto, Biometric API

## 📦 Installation
1. Clone the repository:
   ```bash
   git clone https://github.com/Knouxai/nexar.git
   ```
2. Open the project in **Android Studio (Hedgehog or newer)**.
3. Sync Gradle and ensure all dependencies are downloaded.
4. Build and run on an Android device (API 26+).

## 🔐 Security Note
All sensitive projects are encrypted using AES-256 GCM. Biometric authentication is required to access the secure mode if enabled in settings.

## 📜 License
Proprietary - Knoux Art Studio
