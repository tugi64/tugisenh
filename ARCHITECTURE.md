# tugisENH - Proje Özeti ve Mimari Dokümantasyonu

## 📖 Genel Bakış

**tugisENH** (TUGIS Electrical Engineering Helper), elektrik mühendisleri ve teknisyenleri için geliştirilmiş profesyonel bir Android uygulamasıdır. B-PRO EDS benzeri kapsamlı elektrik tasarım ve hesaplama özellikleri sunar.

### Versiyon Bilgileri
- **Versiyon**: 1.0.0
- **Min SDK**: 24 (Android 7.0 Nougat)
- **Target SDK**: 34 (Android 14)
- **Compile SDK**: 34
- **Dil**: Kotlin 1.9.20

## 🏗️ Mimari

### Genel Mimari: MVVM (Model-View-ViewModel)

```
┌─────────────────────────────────────────────────────────┐
│                     UI Layer (View)                      │
│                  Jetpack Compose                         │
│   ┌──────────┐  ┌──────────┐  ┌──────────┐             │
│   │  Cable   │  │  Power   │  │Materials │             │
│   │  Screen  │  │  Screen  │  │  Screen  │             │
│   └──────────┘  └──────────┘  └──────────┘             │
└────────────────────┬────────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────────┐
│                  ViewModel Layer                         │
│   ┌──────────┐  ┌──────────┐  ┌──────────┐             │
│   │  Cable   │  │  Power   │  │Compensation            │
│   │ViewModel │  │ViewModel │  │ViewModel │             │
│   └──────────┘  └──────────┘  └──────────┘             │
└────────────────────┬────────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────────┐
│                  Domain Layer                            │
│               Business Logic                             │
│   ┌──────────────────────────────────────┐             │
│   │    ElectricalCalculator (Utils)     │             │
│   │  • Cable calculations                │             │
│   │  • Power calculations                │             │
│   │  • Motor calculations                │             │
│   │  • Compensation calculations         │             │
│   └──────────────────────────────────────┘             │
└────────────────────┬────────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────────┐
│                   Data Layer                             │
│   ┌──────────┐  ┌──────────┐  ┌──────────┐             │
│   │  Models  │  │Repository│  │  Room DB │             │
│   │          │  │ (Future) │  │ (Future) │             │
│   └──────────┘  └──────────┘  └──────────┘             │
└─────────────────────────────────────────────────────────┘
```

## 📦 Modül Yapısı

### 1. UI Katmanı (`ui/`)

#### Screens
- **CalculationsScreen.kt**: Ana hesaplama modülleri listesi
- **CableScreen.kt**: Kablo kesit hesaplama ekranı
- **PowerScreen.kt**: Güç hesaplamaları ekranı
- **MaterialsScreen.kt**: Elektrik malzemeleri kataloğu

#### Theme
- **Color.kt**: Renk tanımlamaları
- **Type.kt**: Typography ayarları
- **Theme.kt**: Ana Material3 tema

#### Components (Gelecek)
- Yeniden kullanılabilir UI bileşenleri

### 2. ViewModel Katmanı (`viewmodel/`)

```kotlin
CableViewModel
├── calculateCable()
├── calculationResult: StateFlow
└── isCalculating: StateFlow

PowerViewModel
├── calculatePower()
├── calculateFromPower()
├── calculationResult: StateFlow
└── isCalculating: StateFlow

MotorViewModel
├── calculateMotor()
├── calculationResult: StateFlow
└── isCalculating: StateFlow

CompensationViewModel
├── calculateCompensation()
├── calculationResult: StateFlow
└── isCalculating: StateFlow
```

### 3. Domain Katmanı (`utils/`)

**ElectricalCalculator**: Tüm elektrik hesaplamalarını gerçekleştiren singleton sınıf

```kotlin
object ElectricalCalculator {
    // Sabitler
    const val COPPER_RESISTIVITY = 0.0175
    const val ALUMINUM_RESISTIVITY = 0.0283
    const val MAX_VOLTAGE_DROP_PERCENT = 3.0
    
    // Ana fonksiyonlar
    fun calculateCableCrossSection(...)
    fun calculatePower(...)
    fun calculateMotorParameters(...)
    fun calculateCompensation(...)
    fun calculateVoltageDrop(...)
    fun calculateShortCircuitCurrent(...)
    fun calculateEarthingResistance(...)
    
    // Yardımcı fonksiyonlar
    private fun getTempCorrectionFactor(...)
    private fun getCrossSectionFromCurrent(...)
    private fun getNextStandardCrossSection(...)
    private fun getMaxCurrentForCrossSection(...)
}
```

### 4. Data Katmanı (`data/`)

#### Models (`data/model/ElectricalModels.kt`)

```kotlin
// Temel veri sınıfları
data class CableCrossSection
data class CableCalculationResult
data class PowerCalculationResult
data class MotorParameters
data class CompensationResult
data class TransformerParameters
data class ProtectionDeviceResult
data class LightingCalculationResult

// Enum sınıfları
enum class CableType
enum class InstallationType
enum class PhaseType
enum class MotorStartingMethod
enum class MotorServiceType
enum class ProtectionDeviceType
```

## 🔧 Teknoloji Stack

### Core
- **Kotlin**: 1.9.20
- **Kotlin Coroutines**: 1.7.3
- **Android Gradle Plugin**: 8.2.0

### UI
- **Jetpack Compose**: 2024.02.00 BOM
- **Material Design 3**: Latest
- **Compose Navigation**: 2.7.6

### Architecture Components
- **Lifecycle ViewModel**: 2.7.0
- **Lifecycle Runtime**: 2.7.0

### Database (Planlı)
- **Room**: 2.6.1
- **KSP**: 1.9.20-1.0.14

### Utilities
- **Gson**: 2.10.1
- **DataStore**: 1.0.0 (Planlı)

### Testing
- **JUnit**: 4.13.2
- **Espresso**: 3.5.1
- **Compose UI Test**: Latest

## 📊 Veri Akışı

### Kablo Hesaplama Örneği

```
Kullanıcı Input
    │
    ▼
CableScreen (UI)
    │ (parametreler)
    ▼
CableViewModel.calculateCable()
    │
    ▼
ElectricalCalculator.calculateCableCrossSection()
    │ (hesaplama mantığı)
    ├─► Akım hesaplama
    ├─► Sıcaklık düzeltme
    ├─► Gerilim düşümü hesaplama
    ├─► Standart kesite yuvarla
    └─► Uyarılar oluştur
    │
    ▼
CableCalculationResult
    │
    ▼
StateFlow güncelleme
    │
    ▼
CableScreen (Sonuç gösterimi)
```

## 🎯 Özellik Listesi

### ✅ Tamamlanan Özellikler

1. **Kablo Kesit Hesaplama**
   - Güç, uzunluk, gerilim bazlı hesaplama
   - 5 farklı kablo tipi (NYM, NYY, NYAF, XVB, NA2XY)
   - 6 farklı montaj şekli
   - Sıcaklık düzeltme faktörü
   - Gerilim düşümü kontrolü
   - Akım taşıma kapasitesi kontrolü
   - Standart kesitlere yuvarlatma

2. **Güç Hesaplamaları**
   - Akımdan güç hesaplama
   - Güçten akım hesaplama
   - Aktif, reaktif, görünür güç
   - 1 faz / 3 faz desteği
   - Güç faktörü ve verim hesabı

3. **Malzeme Kataloğu**
   - 5 kategori (Kablo, Koruma, Tesisat, Aydınlatma, Güç)
   - Detaylı teknik özellikler
   - Genişletilebilir kart tasarımı

4. **UI/UX**
   - Material Design 3
   - Bottom Navigation
   - Responsive tasarım
   - Input validation
   - Loading states

### 🔄 Geliştirilmekte

1. Motor hesaplamaları
2. Kompanzasyon hesabı
3. Aydınlatma hesabı
4. Kısa devre hesabı

### ⏳ Planlanmış

1. Proje kaydetme/yükleme
2. PDF rapor oluşturma
3. Karanlık tema
4. Çoklu dil desteği
5. Tek hat şema çizimi

## 🧮 Hesaplama Formülleri

### Kablo Kesit Hesabı

**1 Faz İçin:**
```
S = (2 × ρ × I × L) / ΔU
```

**3 Faz İçin:**
```
S = (√3 × ρ × I × L) / ΔU
```

Değişkenler:
- S: Kesit (mm²)
- ρ: Özgül direnç (Ω·mm²/m)
- I: Akım (A)
- L: Uzunluk (m)
- ΔU: İzin verilen gerilim düşümü (V)

### Güç Hesaplamaları

**1 Faz:**
```
P = U × I × cos φ
S = U × I
Q = √(S² - P²)
```

**3 Faz:**
```
P = √3 × U × I × cos φ
S = √3 × U × I
Q = √(S² - P²)
```

### Akım Hesabı

**1 Faz:**
```
I = P / (U × cos φ)
```

**3 Faz:**
```
I = P / (√3 × U × cos φ)
```

## 🔐 Güvenlik ve Standartlar

### Uyumluluk
- **IEC 60364**: Alçak gerilim elektrik tesisatları
- **TS EN 50110**: Elektrikli tesislerde çalışma
- **Türk Elektrik Tesisatı Yönetmeliği**

### Kablo Standartları
- **NYM**: TS EN 50525-1
- **NYY**: TS IEC 60502-1
- **XVB**: TS EN 60502-1

### Koruma Standartları
- **MCB**: IEC 60898
- **MCCB**: IEC 60947-2
- **RCD**: IEC 61008/61009

## 📱 Kullanıcı Arayüzü

### Navigasyon
- **Bottom Navigation Bar**: 4 ana sekme
- **Tab Navigation**: Malzeme kategorileri

### Ekran Akışı
```
MainActivity
│
├─► CalculationsScreen (Tab 0)
│   └─► Hesaplama modülleri listesi
│
├─► CableScreen (Tab 1)
│   ├─► Parametre girişi
│   ├─► Hesaplama
│   └─► Sonuç gösterimi
│
├─► PowerScreen (Tab 2)
│   ├─► Mod seçimi
│   ├─► Parametre girişi
│   ├─► Hesaplama
│   └─► Sonuç gösterimi
│
└─► MaterialsScreen (Tab 3)
    ├─► Kategori seçimi
    └─► Malzeme listesi
```

## 🧪 Test Stratejisi

### Unit Tests
- ElectricalCalculator fonksiyonları
- ViewModel iş mantığı
- Data model validasyonları

### Integration Tests
- ViewModel ↔ Calculator entegrasyonu
- Repository ↔ Database (gelecek)

### UI Tests
- Composable fonksiyonlar
- Kullanıcı akışları
- Input validasyonları

## 📈 Performans

### Optimizasyonlar
- Lazy loading (LazyColumn)
- State hoisting
- Recomposition optimizasyonu
- ProGuard/R8 kod küçültme

### Hedefler
- App başlatma: < 2 saniye
- Hesaplama süresi: < 100ms
- Memory footprint: < 50MB

## 🚀 Deployment

### Build Variants
- **Debug**: Geliştirme ve test
- **Release**: Production ready, optimized

### Signing
- Keystore ile imzalama
- Play App Signing kullanımı

### Distribution
- Google Play Store (planlı)
- APK direct distribution

## 📞 Destek ve Dokümantasyon

- **README.md**: Genel bilgi ve kurulum
- **SETUP.md**: Detaylı kurulum rehberi
- **TODO.md**: Geliştirme planı
- **CONTRIBUTING.md**: Katkıda bulunma rehberi
- **ARCHITECTURE.md**: Bu dosya

## 🔄 Versiyon Yönetimi

### Semantic Versioning
```
MAJOR.MINOR.PATCH
1.0.0
```

- **MAJOR**: Geriye uyumsuz değişiklikler
- **MINOR**: Geriye uyumlu özellikler
- **PATCH**: Geriye uyumlu hatadüzeltmeleri

## 🎨 UI/UX Prensipleri

1. **Material Design 3**: Modern, tutarlı tasarım
2. **Accessibility**: Herkes için erişilebilir
3. **Responsive**: Tüm ekran boyutları
4. **Performance**: Hızlı ve akıcı
5. **Simplicity**: Basit ve anlaşılır

## 📊 Metrikler ve Analytics (Gelecek)

- Kullanım istatistikleri
- Popüler hesaplama modülleri
- Hata raporlama
- Performans metrikleri

---

**Son Güncelleme**: 2024-12-06
**Doküman Versiyonu**: 1.0.0
**Hazırlayan**: TUGIS Software

