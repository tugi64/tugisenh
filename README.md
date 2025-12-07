# tugisENH - Elektrik Tasarım ve Hesaplama Programı

**tugisENH**, elektrik mühendisleri ve teknisyenleri için geliştirilmiş profesyonel bir Android uygulamasıdır. B-PRO EDS benzeri tam özellikli elektrik tasarım ve hesaplama yazılımıdır.

## 🎯 Proje Hakkında

tugisENH, elektrik tesisatı tasarımı ve hesaplamaları için ihtiyaç duyulan tüm araçları bir arada sunan kapsamlı bir mobil uygulamadır. Projenin amacı, elektrik mühendislerinin ve teknisyenlerinin sahada veya ofiste hızlı ve doğru hesaplamalar yapabilmesini sağlamaktır.

## ✨ Özellikler

### 📊 Hesaplama Modülleri
- **Kablo Kesit Hesabı**: Akım ve gerilim düşümüne göre kablo kesit seçimi
- **Güç Hesaplamaları**: Aktif, reaktif ve görünür güç hesapları
- **Motor Hesaplamaları**: Motor akımı, güç ve koruma hesapları
- **Kompanzasyon**: Reaktif güç kompanzasyonu hesabı
- **Gerilim Düşümü**: Hat gerilim düşümü hesaplama
- **Kısa Devre Hesabı**: Kısa devre akımı ve şalter seçimi
- **Aydınlatma Hesabı**: Aydınlatma seviyesi ve armatür hesabı
- **Topraklama**: Topraklama direnci hesabı
- **Trafo Hesaplamaları**: Trafo gücü ve akım hesapları
- **Ohm Kanunu**: Temel elektrik hesaplamaları

### 📚 Malzeme Kataloğu
- Kablolar (NYM, NYY, NYAF, XVB, NA2XY)
- Koruma Cihazları (MCB, MCCB, RCD)
- Tesisat Malzemeleri
- Aydınlatma Ekipmanları
- Güç Ekipmanları

### 🎨 Modern Kullanıcı Arayüzü
- Material Design 3
- Jetpack Compose
- Karanlık tema desteği (planlanıyor)
- Tablet desteği

## 🛠️ Teknoloji Stack

### Framework & Dil
- **Kotlin** - Modern Android geliştirme dili
- **Android SDK** - Min SDK 24 (Android 7.0), Target SDK 34 (Android 14)
- **Jetpack Compose** - Modern UI toolkit

### Kütüphaneler
- **Material 3** - Material Design 3 UI bileşenleri
- **Lifecycle ViewModel** - MVVM mimarisi
- **Kotlin Coroutines** - Asenkron işlemler
- **Room Database** - Yerel veritabanı (planlanıyor)
- **Navigation Compose** - Navigasyon yönetimi
- **DataStore** - Ayarlar ve tercihler (planlanıyor)

## 📱 Kurulum

### Gereksinimler
- Android Studio Hedgehog (2023.1.1) veya üzeri
- JDK 17
- Android SDK 34
- Gradle 8.2.0

### Projeyi Çalıştırma
1. Projeyi klonlayın:
   ```bash
   git clone https://github.com/yourusername/tugisENH.git
   ```

2. Android Studio'da açın:
   - File > Open
   - tugisENH klasörünü seçin

3. Gradle Sync yapın:
   - Sync Now butonuna tıklayın

4. Uygulamayı çalıştırın:
   - Run > Run 'app'
   - Veya Shift+F10

## 📖 Kullanım

### Kablo Kesit Hesaplama
1. "Kablo" sekmesine gidin
2. Güç, uzunluk, gerilim değerlerini girin
3. Faz tipi, kablo tipi ve montaj şeklini seçin
4. "HESAPLA" butonuna tıklayın
5. Önerilen kesit ve detayları görüntüleyin

### Güç Hesaplamaları
1. "Güç" sekmesine gidin
2. Hesaplama modunu seçin (Akımdan/Güçten)
3. Gerekli parametreleri girin
4. "HESAPLA" butonuna tıklayın
5. Aktif, reaktif ve görünür güç sonuçlarını görüntüleyin

### Malzeme Kataloğu
1. "Malzeme" sekmesine gidin
2. Kategori seçin (Kablolar, Koruma, vb.)
3. Malzeme kartlarına tıklayarak detayları görüntüleyin

## 🔧 Geliştirme

### Proje Yapısı
```
app/
├── src/main/
│   ├── java/com/tugis/tugisenf/
│   │   ├── MainActivity.kt              # Ana aktivite
│   │   ├── TugisApplication.kt          # Application sınıfı
│   │   ├── data/
│   │   │   ├── model/                   # Veri modelleri
│   │   │   └── repository/              # Repository katmanı
│   │   ├── ui/
│   │   │   ├── components/              # Yeniden kullanılabilir componentler
│   │   │   ├── screens/                 # Ekranlar
│   │   │   └── theme/                   # Tema ve stiller
│   │   ├── utils/                       # Yardımcı sınıflar
│   │   │   └── ElectricalCalculator.kt  # Hesaplama motoru
│   │   └── viewmodel/                   # ViewModel sınıfları
│   └── res/                             # Kaynaklar
└── build.gradle.kts
```

### Yeni Özellik Ekleme
1. Model sınıfını `data/model/` klasörüne ekleyin
2. ViewModel oluşturun `viewmodel/` klasöründe
3. Screen composable'ını `ui/screens/` klasörüne ekleyin
4. ElectricalCalculator'a hesaplama fonksiyonu ekleyin

## 📝 B-PRO EDS Uyumluluğu

Bu proje, B-PRO EDS elektrik tasarım yazılımının özelliklerinden esinlenerek geliştirilmiştir:
- Kapsamlı elektrik hesaplama araçları
- Standartlara uygun hesaplamalar
- Profesyonel raporlama (planlanıyor)
- Proje kaydetme/yükleme (planlanıyor)
- PDF/Excel çıktı (planlanıyor)

## 🚀 Gelecek Özellikler

- [ ] Proje kaydetme ve yükleme
- [ ] PDF rapor oluşturma
- [ ] Excel dışa aktarma
- [ ] Karanlık tema
- [ ] Çoklu dil desteği
- [ ] Bulut senkronizasyonu
- [ ] Şablon projeleri
- [ ] Gelişmiş hesaplama modülleri
- [ ] Tek hat şema çizimi
- [ ] Malzeme fiyat takibi

## 📄 Lisans

Tüm hakları saklıdır. © 2024 tugisENH

## 👨‍💻 Geliştirici

**TUGIS Software**

## 📞 İletişim

Sorularınız veya önerileriniz için lütfen iletişime geçin.

---

**Not**: Bu proje aktif geliştirme aşamasındadır. Özellikler ve dokümantasyon sürekli güncellenmektedir.


