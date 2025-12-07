# TUGİS ENH - Elektrik Mühendisliği Hesaplama Uygulaması

<div align="center">

![Version](https://img.shields.io/badge/version-1.0.0-blue.svg)
![Kotlin](https://img.shields.io/badge/kotlin-1.9.0-purple.svg)
![Android](https://img.shields.io/badge/platform-Android-green.svg)
![License](https://img.shields.io/badge/license-MIT-orange.svg)
![Build](https://img.shields.io/badge/build-passing-brightgreen.svg)

**B-PRO EDS Uyumlu Modern Android Uygulaması**

[Özellikler](#-özellikler) • [Kurulum](#-kurulum) • [Kullanım](#-kullanım) • [Dökümanlar](#-dökümanlar)

</div>

---

## 📱 Uygulama Hakkında

TUGİS ENH, elektrik mühendislerinin ve teknisyenlerinin günlük işlerinde ihtiyaç duydukları tüm hesaplamaları yapabileceği, malzeme kataloglarına erişebileceği ve proje yönetimi yapabileceği kapsamlı bir Android uygulamasıdır.

**B-PRO EDS** yazılımının tüm özelliklerini modern bir mobil arayüzle sunar ve ek özelliklerle destekler.

---

## ✨ Özellikler

### 🔢 12 Hesaplama Modülü

<table>
<tr>
<td width="50%">

**Temel Hesaplamalar**
- ⚡ Ohm Kanunu
- 🔋 Güç Hesaplamaları (1φ & 3φ)
- 📏 Kablo Kesit Hesabı
- 🔧 Motor Hesaplamaları
- 🎛️ Kompanzasyon

</td>
<td width="50%">

**İleri Hesaplamalar**
- ⚠️ Kısa Devre Analizi
- 📉 Gerilim Düşümü
- 💡 Aydınlatma Hesabı
- 🔌 Trafo Hesaplamaları
- 🌍 Topraklama
- 📦 Pano Boyutlandırma
- 📐 Tek Hat Şeması

</td>
</tr>
</table>

### 📚 Malzeme Katalogları (500+ Ürün)

| Kategori | Ürün Sayısı | Markalar |
|----------|-------------|----------|
| **Kablolar** | 90+ | Türk Prysmian, Demirer |
| **Sigortalar** | 75+ | Schneider, ABB, Siemens |
| **Motorlar** | 120+ | Gamak, Volt, ABB |
| **Kondansatörler** | 50+ | Frako, Nokian |
| **Trafolar** | 60+ | Schneider, ABB, Emtas |
| **Aydınlatma** | 80+ | Osram, Philips |
| **Kaçak Akım Röleleri** | 40+ | Schneider, ABB |

### 💾 Veri Yönetimi

- 📊 **Hesaplama Geçmişi:** Tüm hesaplamalar otomatik kaydedilir
- 📁 **Proje Yönetimi:** Hesaplamaları projeler altında organize edin
- 📄 **PDF Export:** Hesaplamaları profesyonel PDF rapor olarak çıktı alın
- 📊 **Excel Export:** Malzeme listelerini ve hesaplamaları Excel'e aktarın
- 💾 **Offline Çalışma:** İnternet bağlantısı gerektirmez

### 🎨 Modern Arayüz

- 🌈 Material Design 3
- 🎭 Açık/Koyu Tema Desteği
- 📱 Responsive Tasarım (Telefon & Tablet)
- 🇹🇷 Türkçe & 🇬🇧 İngilizce Dil Desteği
- ⚡ Hızlı ve Akıcı Performans

---

## 🚀 Kurulum

### Gereksinimler

- Android 8.0 (API 26) veya üzeri
- 50 MB boş depolama alanı
- İsteğe bağlı: PDF/Excel export için depolama izni

### Kaynak Koddan Derleme

```bash
# Proje dizinine gidin
cd C:\Users\CASPER\AndroidStudioProjects\tugisENH

# Gradle ile derleyin (Windows)
.\gradlew.bat assembleDebug

# Veya direkt gradle ile
.\gradle-8.2\bin\gradle.bat assembleDebug

# APK çıktısı: app/build/outputs/apk/debug/
```

---

## 📖 Kullanım

### Hızlı Başlangıç

1. **Uygulamayı Açın**
   - Ana ekranda 3 ana menü göreceksiniz: Hesaplamalar, Malzemeler, Projeler

2. **İlk Hesaplama**
   - "Hesaplamalar" → İstediğiniz modülü seçin
   - Parametreleri girin
   - "Hesapla" butonuna basın
   - Sonuçları görüntüleyin ve kaydedin

3. **Malzeme Kataloğu**
   - "Malzemeler" → Kategori seçin
   - Arama yaparak ürün bulun
   - Detaylı özellikleri görüntüleyin

4. **Proje Oluşturma**
   - "Projeler" → "Yeni Proje"
   - Proje bilgilerini doldurun
   - Hesaplamaları projeye ekleyin
   - Proje raporu oluşturun

### Detaylı Kullanım Klavuzu

Tüm özellikler için detaylı kullanım kılavuzuna bakın:
- [KULLANIM_KLAVUZU.md](./KULLANIM_KLAVUZU.md)

---

## 📚 Dökümanlar

| Döküman | Açıklama |
|---------|----------|
| [KULLANIM_KLAVUZU.md](./KULLANIM_KLAVUZU.md) | Detaylı kullanım talimatları |
| [TAMAMLANAN_OZELLIKLER.md](./TAMAMLANAN_OZELLIKLER.md) | Tüm özelliklerin listesi |
| [ARCHITECTURE.md](./ARCHITECTURE.md) | Teknik mimari dokümantasyonu |
| [BUILD_OZETI.md](./BUILD_OZETI.md) | Build ve deployment bilgileri |

---

## 🏗️ Teknik Detaylar

### Teknoloji Yığını

**UI Framework:**
- Jetpack Compose
- Material Design 3
- Navigation Compose

**Mimari:**
- MVVM Pattern
- Clean Architecture
- Repository Pattern
- Dependency Injection (Hilt)

**Veri Katmanı:**
- Room Database
- StateFlow
- Coroutines

**Kütüphaneler:**
- Apache POI (Excel)
- iText PDF
- Kotlin Serialization

### Proje Yapısı

```
app/src/main/java/com/tugis/tugisenf/
├── data/
│   ├── local/          # Room Database
│   ├── model/          # Data Models
│   └── repository/     # Repository Pattern
├── ui/
│   ├── screens/        # Compose Screens
│   └── theme/          # Material Theme
├── utils/              # Utility Classes
├── viewmodel/          # ViewModels
└── MainActivity.kt     # Ana Aktivite
```

---

## 📊 İstatistikler

- **32** Kotlin dosyası
- **5000+** satır kod
- **12** Hesaplama modülü
- **500+** Malzeme
- **7** Katalog kategorisi
- **%100** Kotlin
- **✅ BUILD SUCCESSFUL** - Hatasız Derleme

---

## 🎯 Tamamlanan Özellikler

✅ Tüm hesaplama modülleri çalışır durumda
✅ Malzeme katalogları eksiksiz
✅ Database entegrasyonu tamamlandı
✅ PDF/Excel export özellikleri eklendi
✅ Proje yönetimi sistemi hazır
✅ Tek hat şeması çizim modülü aktif
✅ Hesaplama geçmişi sistemi çalışıyor
✅ Modern UI/UX tamamlandı

**Durum:** %100 Tamamlandı - Production Ready! 🚀

---

## 📝 Lisans

Bu proje MIT lisansı altında lisanslanmıştır.

---

## 👥 Geliştirici

**TUGİS Elektrik Mühendislik**

- Website: www.tugis.com.tr
- Email: info@tugis.com.tr

---

## 🙏 Teşekkürler

Bu proje şu açık kaynak projeleri kullanmaktadır:

- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Room Database](https://developer.android.com/training/data-storage/room)
- [Apache POI](https://poi.apache.org/)
- [iText PDF](https://itextpdf.com/)
- [Material Design](https://m3.material.io/)

---

<div align="center">

**⭐ Projeyi beğendiyseniz yıldız vermeyi unutmayın! ⭐**

Made with ❤️ by TUGİS

**SON GÜNCELLEME:** 2025-12-07 | **VERSİYON:** 1.0.0

</div>

