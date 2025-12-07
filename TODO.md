# tugisENH - Geliştirme Planı ve TODO Listesi

## 🎯 Proje Hedefleri

tugisENH, B-PRO EDS benzeri elektrik mühendisleri ve teknisyenleri için geliştirilmiş profesyonel bir Android uygulamasıdır.

**Versiyon 1.0.0 Hedefi**: Tam özellikli elektrik hesaplama ve tasarım uygulaması

---

## ✅ Faz 1: Temel Altyapı - TAMAMLANDI

- [x] Proje yapısı oluşturma
- [x] Gradle konfigürasyonu (KSP dahil)
- [x] AndroidManifest ve temel dosyalar
- [x] Material Design 3 tema entegrasyonu
- [x] Jetpack Compose UI kurulumu
- [x] Ana navigasyon yapısı
- [x] 4 ana menü ekranı (Hesaplamalar, Kablo, Güç, Malzeme)
- [x] ElectricalCalculator motoru
- [x] Veri modelleri (ElectricalModels.kt)
- [x] ViewModel sınıfları
- [x] README ve SETUP dokümanları

---

## ✅ Faz 2: Temel Ekranlar - TAMAMLANDI

### A. Kablo Hesaplama Ekranı
- [x] UI tasarımı
- [x] Parametre girişleri (güç, uzunluk, gerilim)
- [x] Faz tipi seçimi (1 faz / 3 faz)
- [x] Kablo tipi seçimi (NYM, NYY, NYAF, XVB, NA2XY)
- [x] Montaj şekli seçimi
- [x] Ortam sıcaklığı ayarı
- [x] Hesaplama fonksiyonu entegrasyonu
- [x] Sonuç gösterimi (önerilen kesit, gerilim düşümü, uyarılar)
- [x] CableViewModel entegrasyonu

### B. Güç Hesaplama Ekranı
- [x] UI tasarımı
- [x] Hesaplama modu seçimi (Akımdan/Güçten)
- [x] Parametre girişleri
- [x] Faz tipi seçimi
- [x] Güç faktörü ve verim ayarı
- [x] Hesaplama fonksiyonu
- [x] Sonuç gösterimi (P, Q, S, cos φ, I)
- [x] PowerViewModel entegrasyonu

### C. Malzeme Kataloğu Ekranı
- [x] Kategori sekmeli tasarım
- [x] Kablo malzemeleri (NYM, NYY, NYAF, XVB)
- [x] Koruma cihazları (MCB, MCCB, RCD)
- [x] Tesisat malzemeleri
- [x] Aydınlatma ekipmanları
- [x] Güç ekipmanları
- [x] Genişletilebilir malzeme kartları

### D. Ana Hesaplamalar Ekranı
- [x] Hesaplama modülleri listesi
- [x] 10 farklı hesaplama modülü kartı
- [x] İkonlu navigasyon kartları

---

## 🔄 Faz 3: Gelişmiş Hesaplama Modülleri - DEVAM EDİYOR

### A. Ohm Kanunu Hesaplayıcı
- [ ] UI ekranı oluşturma
- [ ] V, I, R hesaplama seçenekleri
- [ ] Hesaplama mantığı
- [ ] Sonuç gösterimi

### B. Motor Hesaplayıcı
- [ ] Motor parametreleri ekranı
- [ ] Güç, gerilim, cos φ, verim girişleri
- [ ] Kalkış yöntemi seçimi (DOL, Y-Δ, Soft Starter, VFD)
- [ ] Motor tipi seçimi
- [ ] Nominal ve kalkış akımı hesaplama
- [ ] Kablo ve koruma cihazı önerisi
- [ ] MotorViewModel oluşturma

### C. Kompanzasyon Hesaplayıcı
- [ ] UI ekranı
- [ ] Mevcut cos φ ve hedef cos φ girişi
- [ ] Aktif güç girişi
- [ ] Gerekli kondansatör kapasitesi hesaplama
- [ ] Enerji tasarrufu hesabı
- [ ] Amortisman süresi hesabı
- [ ] CompensationViewModel entegrasyonu

### D. Gerilim Düşümü Hesaplayıcı
- [ ] Basit hat gerilim düşümü
- [ ] Kablo parametreleri
- [ ] Uzunluk ve akım girişi
- [ ] Yüzde gerilim düşümü gösterimi

### E. Kısa Devre Hesaplayıcı
- [ ] Trafo parametreleri
- [ ] Hat empedansı
- [ ] Kısa devre akımı (Ik3, Ik2, Ik1)
- [ ] Kesme gücü hesaplama
- [ ] Şalter seçim önerisi

### F. Aydınlatma Hesaplayıcı
- [ ] Alan bilgileri (m²)
- [ ] İstenilen lux seviyesi
- [ ] Armatür tipi ve özellikleri
- [ ] Armatür sayısı hesaplama
- [ ] Kullanım ve bakım faktörü

### G. Trafo Hesaplayıcı
- [ ] Trafo gücü hesaplama
- [ ] Primer/Sekonder akım
- [ ] Yük hesaplama
- [ ] Verim ve kayıp hesabı

### H. Topraklama Hesaplayıcı
- [ ] Toprak direnci hesabı
- [ ] Elektrot sayısı
- [ ] Toprak özgül direnci
- [ ] TS EN standartlarına uygunluk

---

## 🔄 Faz 4: Veritabanı ve Veri Yönetimi - PLANLANMIŞ

### A. Room Database
- [ ] Database sınıfı oluşturma
- [ ] DAO (Data Access Object) interface'leri
- [ ] Entity sınıfları
- [ ] Migration stratejisi

### B. Proje Kaydetme
- [ ] Proje veri modeli
- [ ] Kaydetme/Yükleme fonksiyonları
- [ ] Proje listesi ekranı
- [ ] Proje detay ekranı

### C. Hesaplama Geçmişi
- [ ] Geçmiş hesaplamaları kaydetme
- [ ] Geçmiş listesi ekranı
- [ ] Geçmiş detayları görüntüleme
- [ ] Geçmişten yeniden hesaplama

---

## 🔄 Faz 5: Raporlama ve Çıktı - PLANLANMIŞ

### A. PDF Oluşturma
- [ ] PDF library entegrasyonu (iText veya PDFBox)
- [ ] Hesaplama raporu şablonu
- [ ] Logo ve başlık ekleme
- [ ] Tablo ve grafik oluşturma
- [ ] PDF paylaşma

### B. Excel Çıktısı
- [ ] Apache POI entegrasyonu
- [ ] Excel rapor şablonu
- [ ] Malzeme listesi Excel çıktısı
- [ ] Hesaplama sonuçları Excel

### C. Yazdırma
- [ ] Android Print Framework
- [ ] Yazdırma önizleme
- [ ] Sayfa düzeni ayarları

---

## 🔄 Faz 6: Kullanıcı Deneyimi İyileştirmeleri - PLANLANMIŞ

### A. Ayarlar Ekranı
- [ ] Ayarlar ekranı UI
- [ ] DataStore entegrasyonu
- [ ] Birim tercihleri (mm²/AWG, V/kV)
- [ ] Dil seçimi
- [ ] Tema seçimi (Açık/Koyu/Sistem)
- [ ] Varsayılan değerler

### B. Karanlık Tema
- [ ] Dark theme renk paleti
- [ ] Tema değiştirme fonksiyonu
- [ ] Sistem teması takibi

### C. Tablet Desteği
- [ ] Responsive layout
- [ ] İki sütunlu tasarım
- [ ] Landscape mode optimizasyonu

### D. Onboarding
- [ ] İlk açılış ekranları
- [ ] Uygulama tanıtımı
- [ ] Hızlı kullanım rehberi

---

## 🔄 Faz 7: Gelişmiş Özellikler - GELECEK

### A. Tek Hat Şema
- [ ] Canvas üzerinde çizim
- [ ] Sembol kütüphanesi
- [ ] Zoom ve pan
- [ ] PDF/PNG çıktı

### B. Malzeme Fiyat Takibi
- [ ] Malzeme fiyat veritabanı
- [ ] Güncel fiyat güncelleme
- [ ] Maliyet hesaplama
- [ ] Teklif oluşturma

### C. Bulut Senkronizasyonu
- [ ] Firebase entegrasyonu
- [ ] Kullanıcı hesabı
- [ ] Bulutta proje kaydetme
- [ ] Cihazlar arası senkronizasyon

### D. Çoklu Dil Desteği
- [ ] İngilizce
- [ ] Almanca
- [ ] Arapça
- [ ] strings.xml çevirileri

### E. Şablon Projeleri
- [ ] Hazır proje şablonları
- [ ] Konut tesisatı şablonu
- [ ] Endüstriyel tesis şablonu
- [ ] Şablon import/export

---

## 🧪 Faz 8: Test ve Kalite - PLANLANMIŞ

### A. Unit Testler
- [ ] ElectricalCalculator testleri
- [ ] ViewModel testleri
- [ ] Repository testleri
- [ ] %80+ kod coverage

### B. UI Testler
- [ ] Compose UI testleri
- [ ] Espresso testleri
- [ ] Screenshot testleri

### C. Performans Optimizasyonu
- [ ] Memory leak kontrolü
- [ ] LazyColumn optimizasyonu
- [ ] Compose recomposition analizi
- [ ] ProGuard kuralları optimizasyonu

---

## 🚀 Faz 9: Yayınlama Hazırlığı - PLANLANMIŞ

### A. Google Play Store
- [ ] Play Console hesabı
- [ ] Uygulama ikonları (tüm boyutlar)
- [ ] Screenshot'lar (telefon, tablet)
- [ ] Uygulama açıklaması (TR, EN)
- [ ] Privacy Policy
- [ ] Gizlilik bildirimi
- [ ] APK/AAB imzalama

### B. Dokümantasyon
- [ ] API dokümantasyonu (KDoc)
- [ ] Kullanıcı kılavuzu
- [ ] Video tutorial
- [ ] SSS (FAQ)

---

## 📊 İlerleme Durumu

- **Faz 1**: ✅ %100 Tamamlandı
- **Faz 2**: ✅ %100 Tamamlandı
- **Faz 3**: 🔄 %20 Tamamlandı
- **Faz 4**: ⏳ %0 Başlanmadı
- **Faz 5**: ⏳ %0 Başlanmadı
- **Faz 6**: ⏳ %0 Başlanmadı
- **Faz 7**: ⏳ %0 Başlanmadı
- **Faz 8**: ⏳ %0 Başlanmadı
- **Faz 9**: ⏳ %0 Başlanmadı

**Toplam İlerleme**: ~35%

---

## 🐛 Bilinen Hatalar ve İyileştirmeler

### Yüksek Öncelik
- [ ] Icon.Default.Cable ve diğer extended iconlar kontrol edilmeli
- [ ] Input validation eklenmeli
- [ ] Error handling iyileştirilmeli
- [ ] Loading state'leri görselleştirilmeli

### Orta Öncelik
- [ ] Sonuçları clipboard'a kopyalama
- [ ] Sonuçları paylaşma
- [ ] Favori hesaplamalar
- [ ] Son kullanılan değerler

### Düşük Öncelik
- [ ] Animasyonlar
- [ ] Haptic feedback
- [ ] Sesli geri bildirim
- [ ] Widget desteği

---

## 📝 Notlar

- B-PRO EDS eğitim dokümanı referans alınmaktadır
- IEC 60364, TS EN standartlarına uygunluk hedeflenmektedir
- Türk elektrik tesisatı yönetmeliklerine uygun hesaplamalar yapılmaktadır
- Kablo akım değerleri NYM/NYY katalog değerlerine göre ayarlanmıştır

---

**Son Güncelleme**: 2024-12-06
**Geliştirici**: TUGIS Software
**Versiyon**: 1.0.0-dev

