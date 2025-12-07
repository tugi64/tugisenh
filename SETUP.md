# tugisENH - Kurulum ve Geliştirme Rehberi

## 📋 İçindekiler
1. [Sistem Gereksinimleri](#sistem-gereksinimleri)
2. [Kurulum Adımları](#kurulum-adımları)
3. [Proje Yapısı](#proje-yapısı)
4. [Teknoloji Detayları](#teknoloji-detayları)
5. [Build ve Çalıştırma](#build-ve-çalıştırma)
6. [Sorun Giderme](#sorun-giderme)

## 🖥️ Sistem Gereksinimleri

### Geliştirme Ortamı
- **Android Studio**: Hedgehog (2023.1.1) veya üzeri
- **JDK**: Java 17
- **Gradle**: 8.2.0 (otomatik kurulur)
- **Minimum RAM**: 8 GB (16 GB önerilir)
- **Disk Alanı**: 10 GB boş alan

### Android SDK
- **Compile SDK**: 34 (Android 14)
- **Min SDK**: 24 (Android 7.0 - Nougat)
- **Target SDK**: 34 (Android 14)
- **Build Tools**: 34.0.0

### Kotlin
- **Kotlin Version**: 1.9.20
- **Kotlin Compiler Extension**: 1.5.4

## 📦 Kurulum Adımları

### 1. Android Studio Kurulumu
```bash
# Android Studio'yu indirin:
https://developer.android.com/studio

# Linux için:
sudo snap install android-studio --classic

# macOS için (Homebrew):
brew install --cask android-studio
```

### 2. JDK 17 Kurulumu
```bash
# Windows (Chocolatey):
choco install openjdk17

# Linux (Ubuntu/Debian):
sudo apt install openjdk-17-jdk

# macOS (Homebrew):
brew install openjdk@17
```

### 3. Projeyi Klonlama
```bash
# Git ile klonlama:
git clone https://github.com/yourusername/tugisENH.git
cd tugisENH

# Veya ZIP olarak indirip açın
```

### 4. Android Studio'da Açma
1. Android Studio'yu başlatın
2. **File > Open** seçin
3. `tugisENH` klasörünü seçin
4. **OK** tıklayın
5. Gradle sync işleminin tamamlanmasını bekleyin

### 5. SDK Paketlerini Yükleme
Android Studio'da SDK Manager'ı açın (Tools > SDK Manager):
- ✅ Android 14.0 (API 34)
- ✅ Android SDK Build-Tools 34.0.0
- ✅ Android SDK Platform-Tools
- ✅ Android Emulator

## 📁 Proje Yapısı

```
tugisENH/
├── app/
│   ├── build.gradle.kts                 # App modül build dosyası
│   ├── proguard-rules.pro              # ProGuard kuralları
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml      # Manifest dosyası
│           ├── java/com/tugis/tugisenf/
│           │   ├── MainActivity.kt      # Ana aktivite
│           │   ├── TugisApplication.kt  # Application sınıfı
│           │   ├── data/
│           │   │   ├── model/
│           │   │   │   └── ElectricalModels.kt  # Veri modelleri
│           │   │   └── repository/      # Repository katmanı (TODO)
│           │   ├── ui/
│           │   │   ├── components/      # Paylaşılan UI bileşenleri
│           │   │   ├── screens/
│           │   │   │   ├── CalculationsScreen.kt
│           │   │   │   ├── CableScreen.kt
│           │   │   │   ├── PowerScreen.kt
│           │   │   │   └── MaterialsScreen.kt
│           │   │   └── theme/
│           │   │       ├── Color.kt
│           │   │       ├── Theme.kt
│           │   │       └── Type.kt
│           │   ├── utils/
│           │   │   └── ElectricalCalculator.kt  # Hesaplama motoru
│           │   └── viewmodel/
│           │       └── CalculationViewModels.kt # ViewModel sınıfları
│           └── res/
│               ├── drawable/
│               ├── mipmap-*/
│               ├── values/
│               │   ├── colors.xml
│               │   ├── strings.xml
│               │   └── themes.xml
│               └── xml/
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties
├── build.gradle.kts                     # Root build dosyası
├── settings.gradle.kts                  # Settings dosyası
├── gradle.properties                    # Gradle özellikleri
├── README.md
├── SETUP.md
└── TODO.md
```

## 🔧 Teknoloji Detayları

### Bağımlılıklar

#### Core Android
```kotlin
implementation("androidx.core:core-ktx:1.12.0")
implementation("androidx.appcompat:appcompat:1.6.1")
implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
```

#### Jetpack Compose
```kotlin
implementation(platform("androidx.compose:compose-bom:2024.02.00"))
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.material3:material3")
implementation("androidx.activity:activity-compose:1.8.2")
```

#### Navigation
```kotlin
implementation("androidx.navigation:navigation-compose:2.7.6")
```

#### Room Database (KSP ile)
```kotlin
implementation("androidx.room:room-runtime:2.6.1")
implementation("androidx.room:room-ktx:2.6.1")
ksp("androidx.room:room-compiler:2.6.1")
```

#### Coroutines
```kotlin
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
```

### Mimari

**MVVM (Model-View-ViewModel)**
- **Model**: `data/model/` - Veri sınıfları
- **View**: `ui/screens/` - Compose UI
- **ViewModel**: `viewmodel/` - İş mantığı

**Katmanlar**:
1. **UI Layer**: Compose ekranları
2. **Domain Layer**: ViewModels ve use cases
3. **Data Layer**: Repository ve veri kaynakları

## 🚀 Build ve Çalıştırma

### Gradle Build
```bash
# Clean build
./gradlew clean

# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Tüm testleri çalıştır
./gradlew test
```

### Android Studio'dan Çalıştırma

#### Emulator'da Çalıştırma
1. **AVD Manager** açın (Tools > Device Manager)
2. Yeni sanal cihaz oluşturun:
   - Device: Pixel 6
   - System Image: Android 14 (API 34)
   - RAM: 2048 MB
3. **Run > Run 'app'** (veya Shift+F10)

#### Fiziksel Cihazda Çalıştırma
1. Cihazda **Geliştirici Seçenekleri**ni açın
2. **USB Debugging** aktif edin
3. USB ile bilgisayara bağlayın
4. **Run > Run 'app'**

### Build Variants
```
Debug:
- Hata ayıklama semboллeri
- Logging aktif
- ProGuard kapalı

Release:
- Optimize edilmiş
- ProGuard aktif
- İmzalanmış APK
```

## 🎨 Tema ve Stil

### Material Design 3
- **Dinamik Renk**: Sistem teması ile uyumlu
- **Typography**: Material Design 3 standartları
- **Components**: Material 3 bileşenleri

### Özelleştirme
```kotlin
// Color.kt
val Primary = Color(0xFF006D3D)
val Secondary = Color(0xFF4D6357)

// Theme.kt
MaterialTheme(
    colorScheme = dynamicColorScheme,
    typography = Typography,
    content = content
)
```

## 🧪 Test

### Unit Tests
```bash
./gradlew test
```

### Instrumented Tests
```bash
./gradlew connectedAndroidTest
```

### Test Kapsamı
- Hesaplama fonksiyonları
- ViewModel mantığı
- UI testleri

## 🐛 Sorun Giderme

### Gradle Sync Hatası
```bash
# Gradle cache'i temizle
./gradlew clean --no-daemon

# Android Studio'da:
File > Invalidate Caches > Invalidate and Restart
```

### Build Hatası
```bash
# Gradle wrapper güncelle
./gradlew wrapper --gradle-version=8.2.0

# Dependencies güncelle
./gradlew dependencies --refresh-dependencies
```

### Emulator Açılmıyor
1. AVD Manager > Actions > Cold Boot Now
2. Sanal cihazı silin ve yeniden oluşturun
3. HAXM/KVM donanım hızlandırma kontrol edin

### KSP/Room Hatası
```kotlin
// build.gradle.kts (app)
plugins {
    id("com.google.devtools.ksp") version "1.9.20-1.0.14"
}
```

### Compose Önizleme Çalışmıyor
```kotlin
// @Preview fonksiyonlarını kontrol edin
@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    TugisENHTheme {
        MainScreen()
    }
}
```

## 📱 APK Oluşturma

### Debug APK
```bash
./gradlew assembleDebug
# Konum: app/build/outputs/apk/debug/app-debug.apk
```

### Release APK (İmzalı)
1. Keystore oluşturun:
```bash
keytool -genkey -v -keystore tugisenh.keystore -alias tugisenh -keyalg RSA -keysize 2048 -validity 10000
```

2. `app/build.gradle.kts` güncelleyin:
```kotlin
signingConfigs {
    create("release") {
        storeFile = file("tugisenh.keystore")
        storePassword = "your_password"
        keyAlias = "tugisenh"
        keyPassword = "your_password"
    }
}
```

3. Release build:
```bash
./gradlew assembleRelease
```

## 🔐 ProGuard/R8

ProGuard kuralları `app/proguard-rules.pro` dosyasında:
```proguard
# Kotlin
-keep class kotlin.** { *; }
-keep class kotlinx.** { *; }

# Compose
-keep class androidx.compose.** { *; }

# Data models
-keep class com.tugis.tugisenf.data.model.** { *; }
```

## 📊 Performans Optimizasyonu

### Gradle
```properties
# gradle.properties
org.gradle.jvmargs=-Xmx2048m -XX:MaxMetaspaceSize=512m
org.gradle.parallel=true
org.gradle.caching=true
kotlin.code.style=official
```

### Compose
```kotlin
// Composable fonksiyonları optimize edin
@Composable
fun MyScreen(
    viewModel: MyViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsState()
    // ...
}
```

## 📚 Kaynak ve Dokümantasyon

- [Android Developer Guide](https://developer.android.com)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
- [Material Design 3](https://m3.material.io)

## 🤝 Katkıda Bulunma

1. Fork yapın
2. Feature branch oluşturun (`git checkout -b feature/amazing-feature`)
3. Commit yapın (`git commit -m 'Add amazing feature'`)
4. Push edin (`git push origin feature/amazing-feature`)
5. Pull Request açın

## 📞 Destek

Sorunlar için GitHub Issues kullanın:
https://github.com/yourusername/tugisENH/issues

---

**Son Güncelleme**: 2024-12-06
**Versiyon**: 1.0.0

