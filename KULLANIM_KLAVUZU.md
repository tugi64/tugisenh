# TUGİS ENH - KULLANIM KLAVUZU

## 📱 Uygulamayı Başlatma

### İlk Kullanım
1. Uygulamayı açın
2. Ana ekranda 3 ana bölüm göreceksiniz:
   - **Hesaplamalar** 🔢
   - **Malzemeler** 📦
   - **Projeler** 📁

---

## 🔢 HESAPLAMA EKRANLARI

### 1. Ohm Kanunu
**Kullanım:**
1. Bilinen 2 değeri girin (V, I, R)
2. "Hesapla" butonuna basın
3. Bilinmeyen değer + güç otomatik hesaplanır

**Örnek:**
- Gerilim: 230V
- Akım: 10A
- Sonuç: R=23Ω, P=2300W

---

### 2. Güç Hesaplamaları
**Tek Faz:**
- Gerilim (V) girin
- Akım (A) girin
- Cos φ girin
- Sonuç: P (kW), Q (kVAR), S (kVA)

**3 Faz:**
- Hat Gerilimi (400V)
- Hat Akımı girin
- Sonuçlar otomatik x√3 ile çarpılır

---

### 3. Kablo Kesit Hesabı
**Adımlar:**
1. **Akım** giriniz (örn: 50A)
2. **Uzunluk** giriniz (örn: 100m)
3. **Gerilim** seçin (230V veya 400V)
4. **Kablo Tipi** seçin (NYM, NYY, YVV)
5. **Düşey Seçeneği** belirleyin (Evet/Hayır)

**Sonuçlar:**
- Önerilen kesit (mm²)
- Gerilim düşümü (% ve V)
- Seçilen kablo detayları
- Taşıma kapasitesi kontrolü

---

### 4. Motor Hesaplamaları
**Giriş:**
1. Motor Gücü (kW) - örn: 11 kW
2. Gerilim (V) - örn: 400V
3. Cos φ - örn: 0.85
4. Verim (%) - örn: 90%
5. Kalkış Metodu seçin:
   - DOL (Direkt)
   - Y-Δ (Yıldız-Üçgen)
   - Soft Start
   - VFD (Frekans Konvertör)

**Sonuçlar:**
- Nominal Akım
- Kalkış Akımı
- Önerilen Kablo Kesiti
- Önerilen Sigorta

---

### 5. Kompanzasyon
**Mevcut Durum:**
- Aktif Güç (kW)
- Mevcut Cos φ
- Hedef Cos φ

**Sonuçlar:**
- Gerekli Kondansatör Gücü (kVAR)
- Pano Tipi Önerisi (Sabit/Otomatik)
- Kademe Sayısı (otomatik için)

---

### 6. Kısa Devre Hesabı
**Trafo Bilgileri:**
- Güç (kVA) - örn: 630 kVA
- Primer Gerilim - örn: 34500V
- Sekonder Gerilim - örn: 400V
- Empedans (%) - örn: 4%

**Kablo Bilgileri:**
- Uzunluk (m)
- Kesit (mm²)
- Malzeme (Cu/Al)

**Sonuçlar:**
- Kısa Devre Akımı (kA)
- Tepe Akımı (kA)
- Termal Stres (kA²s)
- Önerilen Şalter (MCB/MCCB/ACB)

---

### 7. Aydınlatma Hesabı
**Alan Bilgileri:**
- En (m) - örn: 10m
- Boy (m) - örn: 8m
- Yükseklik (m) - örn: 3m
- İstenen Işık Şiddeti (lux) - örn: 500 lux

**Armatür Seçimi:**
- LED Panel
- LED Projektör
- Tüp LED

**Sonuçlar:**
- Gerekli Armatür Sayısı
- Yerleşim Önerisi
- Toplam Güç Tüketimi
- Lümen değeri

---

### 8. Trafo Hesaplamaları
**Giriş:**
- Trafo Gücü (kVA)
- Primer/Sekonder Gerilim
- Empedans (%)

**Sonuçlar:**
- Primer Akım
- Sekonder Akım
- No-load kayıpları
- Kısa devre akımı
- Verim hesabı

---

### 9. Topraklama
**Zemin Özellikleri:**
- Toprak özdirenç (Ωm)
- Çubuk uzunluğu (m)
- Çubuk çapı (mm)

**Sonuçlar:**
- Toprak direnci (Ω)
- Gerekli çubuk sayısı
- Dokunma gerilimi
- Adım gerilimi
- Güvenlik analizi

---

### 10. Pano Hesaplamaları
**Yük Bilgileri:**
- Toplam Akım (A)
- Grup Sayısı
- Rezerv (%)

**Sonuçlar:**
- Ana Şalter Seçimi
- Bara Akımı
- Pano Boyutları (H x W x D)
- IP Koruma Sınıfı
- Modül Sayısı

---

### 11. Tek Hat Şeması
**Kullanım:**
1. "Ekle" butonlarından sembol seçin
2. Canvas üzerine tıklayarak yerleştirin
3. Sembollere tıklayarak özelliklerini düzenleyin
4. "Kaydet" ile şemayı saklayın
5. "Paylaş" ile PDF olarak çıktı alın

**Semboller:**
- Trafo
- Şalter (MCB, MCCB, ACB)
- Pano
- Motor
- Topraklama

---

## 📦 MALZEMELER EKRANI

### Katalog Görüntüleme
1. Ana ekrandan "Malzemeler" seçin
2. Kategori seçin:
   - Kablolar
   - Sigortalar
   - Motorlar
   - Kondansatörler
   - Trafolar
   - Aydınlatma
   - Kaçak Akım Röleleri

### Arama ve Filtreleme
- Üst kısımdaki arama kutusunu kullanın
- Ürün adı, marka veya özelliklerle arayın
- Detaylı bilgi için ürüne tıklayın

### Excel Export
1. Sağ üst köşedeki "Export" butonuna basın
2. Excel dosyası otomatik oluşturulur
3. Dosya konumu bildirimde gösterilir

---

## 📁 PROJELER EKRANI

### Yeni Proje Oluşturma
1. "Yeni Proje" butonuna basın
2. Bilgileri doldurun:
   - Proje Adı
   - Müşteri
   - Lokasyon
   - Tarih
3. "Kaydet" butonuna basın

### Proje Yönetimi
- Proje listesinden seçim yapın
- Projeye hesaplama ekleyin
- Proje raporunu görüntüleyin
- PDF/Excel export yapın

---

## 📊 GEÇMİŞ EKRANI

### Hesaplama Geçmişi
- Tüm hesaplamalar otomatik kaydedilir
- Tarih/saat ile listelenir
- Arama yapabilirsiniz
- Detayları görüntüleyebilirsiniz

### İşlemler
- **Görüntüle:** Hesaplama detaylarını göster
- **Tekrar Hesapla:** Aynı parametrelerle tekrar hesapla
- **Sil:** Swipe yaparak sil
- **PDF:** Hesaplamayı PDF olarak kaydet

---

## ⚙️ AYARLAR EKRANI

### Standart Değerler
- Varsayılan gerilim (230V/400V)
- Varsayılan cos φ (0.85)
- Varsayılan verim (90%)
- Güvenlik katsayıları

### Birim Seçimi
- Güç birimi (kW/HP)
- Uzunluk (m/ft)
- Kesit (mm²/AWG)

### Tema
- Açık Tema
- Koyu Tema
- Sistem Temasını Takip Et

### Dil
- Türkçe 🇹🇷
- English 🇬🇧

---

## 📤 EXPORT ÖZELLİKLERİ

### PDF Export
**Neler Dahil:**
- Hesaplama parametreleri
- Sonuçlar tablosu
- Seçilen malzemeler
- Formüller ve açıklamalar
- Şirket logosu (eklenebilir)

**Kullanım:**
1. Herhangi bir hesaplama sonucunda
2. "PDF Kaydet" butonuna basın
3. Dosya oluşturulur ve konum gösterilir

### Excel Export
**İçerik:**
- Malzeme kataloğu (7 sheet)
- Hesaplama geçmişi
- Proje özeti
- Formatlanmış tablolar

**Kullanım:**
1. Malzemeler veya Geçmiş ekranında
2. "Excel Export" butonuna basın
3. Dosya oluşturulur

---

## 🎯 İPUÇLARI

### Hızlı Kullanım
- Son kullanılan değerler otomatik doldurulur
- Sık kullanılan hesaplamalar favorilere eklenebilir
- Swipe ile hızlı silme yapabilirsiniz

### Doğruluk
- Tüm formüller TSE ve IEC standartlarına uygun
- Güvenlik katsayıları otomatik uygulanır
- Katalog değerleri gerçek ürünlerden alınmıştır

### Yedekleme
- Tüm veriler cihazda saklanır
- Manuel backup önerilir
- Export ile yedek alınabilir

---

## 🆘 SORUN GİDERME

### Hesaplama Hataları
- Giriş değerlerini kontrol edin
- Geçerli aralıklarda değer girin
- Kırmızı uyarı mesajlarını okuyun

### Export Sorunları
- Depolama izni verildiğinden emin olun
- Boş alan kontrolü yapın
- Dosya konumunu kontrol edin

### Performans
- Uygulamayı yeniden başlatın
- Eski hesaplamaları temizleyin
- Cihaz hafızasını kontrol edin

---

## 📞 DESTEK

### İletişim
- Email: destek@tugis.com
- Web: www.tugis.com.tr
- Tel: +90 XXX XXX XX XX

### Güncellemeler
- Otomatik güncelleme kontrolü
- Yeni özellik bildirimleri
- Katalog güncellemeleri

---

**SON GÜNCELLEME:** 2025-12-07
**VERSİYON:** 1.0.0
**GELİŞTİRİCİ:** TUGİS Elektrik Mühendislik

