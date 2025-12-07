# 🎯 RUN BUTONU - YAPILACAKLAR LİSTESİ

## ✅ HAZIRLIK TAMAMLANDI

Tüm gerekli düzeltmeler yapıldı:
- ✅ 6 Android Studio yapılandırma dosyası düzeltildi
- ✅ 8 kod hatası düzeltildi (icon extensions)
- ✅ JDK 17 yapılandırıldı
- ✅ Gradle modülleri tanımlandı
- ✅ Run configuration oluşturuldu

## 📋 SİZE DÜŞEN GÖREVLER

### 1️⃣ ADIM 1: Android Studio'yu Kapat (30 saniye)

**MUTLAKA TAMAMEN KAPATIN!**

Windows'ta:
```
- Alt+F4 veya
- File > Exit
- Tüm Android Studio pencerelerini kapatın
```

Kapatıldığını doğrulayın:
- Taskbar'da Android Studio ikonu olmamalı
- Task Manager'da (Ctrl+Shift+Esc) Android Studio process'i olmamalı

---

### 2️⃣ ADIM 2: Android Studio'yu Aç (1 dakika)

1. **Android Studio'yu başlatın**
2. Welcome ekranında:
   - **"Open"** butonuna tıklayın
   - `C:\Users\CASPER\AndroidStudioProjects\tugisENH` klasörünü seçin
   - **OK** tıklayın

---

### 3️⃣ ADIM 3: Gradle Sync Bekleyin (2-5 dakika)

**Otomatik başlayacak!**

Göreceğiniz şeyler:
```
⏳ Alt kısımda: "Gradle sync in progress..."
⏳ İlerleme çubuğu
⏳ Build sekmesinde: "Downloading..." mesajları
```

**SABIR!** İlk sefer 2-5 dakika sürer çünkü:
- Gradle wrapper indiriliyor (~100 MB)
- Android Gradle Plugin indiriliyor (~150 MB)
- Kotlin plugin indiriliyor (~80 MB)
- Jetpack Compose libraries indiriliyor (~150 MB)
- **Toplam: ~500 MB**

İnternet hızınıza bağlı olarak süre değişir.

---

### 4️⃣ ADIM 4: Build Successful Kontrolü (10 saniye)

Gradle Sync bittiğinde göreceksiniz:

✅ **BUILD SUCCESSFUL** mesajı (Build sekmesinde)
✅ **Run butonu ▶️ YEŞIL renge döndü**
✅ **Yanında "app" yazıyor**

Göremediyseniz:
```
File > Sync Project with Gradle Files
Tekrar 2-5 dakika bekleyin
```

---

### 5️⃣ ADIM 5: Emulator Seçin (1-5 dakika)

Run butonunun yanındaki **dropdown**:

**Eğer emulator varsa:**
- Listeden emulator seçin
- Başlatın (▶️ ikonu)

**Eğer emulator yoksa:**
1. **Tools > Device Manager**
2. **➕ Create Device**
3. **Phone** kategorisi > **Pixel 6** seçin > **Next**
4. **System Image**: **API 34** (Android 14.0) seçin
   - İlk seferinde indirilecek (~1.5 GB)
   - **Download** tıklayın ve bekleyin
5. **Next > Finish**
6. **▶️** ile başlatın

---

### 6️⃣ ADIM 6: RUN! (30-60 saniye)

1. **Yeşil Run butonuna ▶️ tıklayın**
2. İlk build olacak (1-2 dakika)
3. APK oluşacak ve yüklenecek
4. **Uygulama açılacak! 🎉**

---

## 🎊 BAŞARI!

Göreceğiniz ekran:

```
╔══════════════════════════════════════╗
║  tugisENH - Elektrik Tasarım Programı ║
╠══════════════════════════════════════╣
║                                      ║
║  Elektrik Hesaplamaları              ║
║                                      ║
║  [10 hesaplama modülü kartları...]   ║
║                                      ║
╠══════════════════════════════════════╣
║ ⚡Hesaplamalar | 🔌Kablo | 💡Güç | 📚Malzeme ║
╚══════════════════════════════════════╝
```

---

## 🧪 İLK TEST

### Kablo Hesaplama:
1. Alt menüden **Kablo** sekmesine gidin
2. Değerleri girin:
   ```
   Güç (W): 3000
   Kablo Uzunluğu (m): 25
   Gerilim (V): 230
   Güç Faktörü (cos φ): 0.85
   Faz Tipi: 1 Faz (220V)
   Kablo Tipi: NYM (PVC İzoleli)
   Montaj Şekli: Boru İçinde
   Ortam Sıcaklığı (°C): 30
   ```
3. **HESAPLA** butonuna tıklayın
4. ✅ **Sonuç**: "Önerilen Kesit: 2.5 mm²" görünmeli

### Güç Hesaplama:
1. Alt menüden **Güç** sekmesine gidin
2. **Akımdan Hesapla** modunu seçin
3. Değerleri girin:
   ```
   Faz Tipi: 3 Faz (380V)
   Gerilim (V): 400
   Akım (A): 10
   Güç Faktörü (cos φ): 0.85
   Verim (η): 1.0
   ```
4. **HESAPLA** butonuna tıklayın
5. ✅ **Sonuç**: Aktif, reaktif ve görünür güç değerleri görünmeli

---

## 🐛 SORUN GİDERME

### Gradle Sync Başlamadıysa:
```
File > Sync Project with Gradle Files
```

### "SDK location not found" Hatası:
```
1. File > Project Structure (Ctrl+Alt+Shift+S)
2. SDK Location sekmesi
3. Android SDK location: C:\Users\CASPER\AppData\Local\Android\Sdk
4. OK
5. File > Sync Project with Gradle Files
```

### "JDK 17 required" Hatası:
```
1. File > Project Structure
2. SDK Location > JDK location
3. "jbr-17" veya "Embedded JDK (17)" seçin
4. OK
```

### Build Hatası:
```
1. Build > Clean Project
2. Build > Rebuild Project
3. Bekleyin (1-2 dakika)
```

### Run Butonu Hala Gri:
```
1. File > Invalidate Caches > Invalidate and Restart
2. Tekrar yüklenince Gradle sync bekleyin
3. Build > Rebuild Project
```

---

## ⏱️ TOPLAM SÜRE TAHMİNİ

| Adım | Süre |
|------|------|
| 1. Android Studio kapat/aç | 1 dk |
| 2. Gradle Sync (ilk) | 3-5 dk |
| 3. Emulator oluştur (yoksa) | 10-15 dk |
| 4. İlk build ve run | 2-3 dk |
| **TOPLAM** | **15-25 dk** |

**Sonraki çalıştırmalar:** Sadece 10-30 saniye!

---

## 📞 YARDIM

Sorun yaşarsanız:

1. **Build sekmesini** kontrol edin (hata mesajları)
2. **Event Log'u** açın (sağ alt köşe)
3. **Gradle Console'u** kontrol edin (sağ altta)

Hata mesajını buraya yazın, yardımcı olabilirim.

---

## ✅ SON KONTROL LİSTESİ

Başlamadan önce:
- [ ] İnternet bağlantınız var mı?
- [ ] En az 2 GB boş disk alanı var mı?
- [ ] Android Studio güncel mi? (Hedgehog 2023.1.1+)
- [ ] Sabırlı olmaya hazır mısınız? (İlk sync uzun sürer)

Hazırsanız:

## 🚀 BAŞLAYIN!

**1. Android Studio'yu KAPATIN**
**2. Android Studio'yu AÇIN**
**3. tugisENH'yi AÇIN**
**4. Gradle Sync BEKLEYİN**
**5. RUN'a TIKLAYIN**

---

## 🎉 BAŞARILAR!

tugisENH uygulamanız çalışmaya hazır!

**Herhangi bir sorun olursa bana yazın!** 💪⚡

