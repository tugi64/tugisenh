# tugisENH'ye Katkıda Bulunma Rehberi

tugisENH projesine katkıda bulunmayı düşündüğünüz için teşekkür ederiz! Bu belge, projeye nasıl katkıda bulunabileceğinizi açıklar.

## 📋 İçindekiler

1. [Geliştirme Ortamı Kurulumu](#geliştirme-ortamı-kurulumu)
2. [Kodlama Standartları](#kodlama-standartları)
3. [Commit Mesajları](#commit-mesajları)
4. [Pull Request Süreci](#pull-request-süreci)
5. [Hata Bildirimi](#hata-bildirimi)
6. [Özellik İstekleri](#özellik-istekleri)

## 🛠️ Geliştirme Ortamı Kurulumu

1. Repository'yi fork edin
2. Fork'unuzu klonlayın:
   ```bash
   git clone https://github.com/YOURUSERNAME/tugisENH.git
   cd tugisENH
   ```
3. Upstream repository'yi ekleyin:
   ```bash
   git remote add upstream https://github.com/tugis/tugisENH.git
   ```
4. Android Studio'da projeyi açın
5. Gradle sync yapın

## 📝 Kodlama Standartları

### Kotlin Stil Rehberi

- [Kotlin Coding Conventions](https://kotlinlang.org/docs/coding-conventions.html) kullanın
- Android Studio'nun otomatik formatlama özelliğini kullanın (Ctrl+Alt+L)

### Adlandırma Kuralları

**Sınıflar**: PascalCase
```kotlin
class CableCalculator
class PowerViewModel
```

**Fonksiyonlar ve Değişkenler**: camelCase
```kotlin
fun calculateCableCrossSection()
val powerFactor = 0.85
```

**Sabitler**: UPPER_SNAKE_CASE
```kotlin
const val MAX_VOLTAGE_DROP = 3.0
const val COPPER_RESISTIVITY = 0.0175
```

**Composable Fonksiyonlar**: PascalCase
```kotlin
@Composable
fun CableScreen()

@Composable
fun MaterialCard(material: Material)
```

### Dokümantasyon

Her public fonksiyon ve sınıf için KDoc yorumu ekleyin:

```kotlin
/**
 * Kablo kesit hesaplaması yapar
 * 
 * @param power Güç (W)
 * @param length Kablo uzunluğu (m)
 * @param voltage Gerilim (V)
 * @return Hesaplama sonucu
 */
fun calculateCableCrossSection(
    power: Double,
    length: Double,
    voltage: Double
): CableCalculationResult
```

### Compose Best Practices

```kotlin
// State'i Composable dışında tut
@Composable
fun MyScreen(
    viewModel: MyViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
    // UI kodu
}

// Preview ekle
@Preview(showBackground = true)
@Composable
fun MyScreenPreview() {
    TugisENHTheme {
        MyScreen()
    }
}
```

## 💬 Commit Mesajları

### Format

```
<tip>(<kapsam>): <kısa açıklama>

<detaylı açıklama>

<footer>
```

### Tipler

- `feat`: Yeni özellik
- `fix`: Hata düzeltme
- `docs`: Dokümantasyon değişikliği
- `style`: Kod formatı (mantık değişikliği yok)
- `refactor`: Kod yeniden yapılandırma
- `test`: Test ekleme/düzenleme
- `chore`: Build/tool değişiklikleri

### Örnekler

```bash
feat(cable): kablo kesit hesaplama ekranı eklendi

- CableScreen composable oluşturuldu
- CableViewModel implementasyonu
- Input validation eklendi

Closes #123
```

```bash
fix(power): güç faktörü validasyonu düzeltildi

Güç faktörü 1'den büyük olamaz kontrolü eklendi

Fixes #456
```

## 🔄 Pull Request Süreci

1. **Branch oluşturun**:
   ```bash
   git checkout -b feature/my-new-feature
   # veya
   git checkout -b fix/my-bug-fix
   ```

2. **Değişikliklerinizi yapın**:
   - Küçük, odaklanmış commitler
   - Her commit derlenmeli
   - Testler yazın

3. **Test edin**:
   ```bash
   ./gradlew test
   ./gradlew connectedAndroidTest
   ```

4. **Lint kontrolü**:
   ```bash
   ./gradlew lint
   ```

5. **Upstream ile senkronize edin**:
   ```bash
   git fetch upstream
   git rebase upstream/main
   ```

6. **Push yapın**:
   ```bash
   git push origin feature/my-new-feature
   ```

7. **Pull Request açın**:
   - Açıklayıcı başlık
   - Ne değişti, neden değişti
   - İlgili issue'yu referans verin
   - Screenshot ekleyin (UI değişiklikleri için)

### PR Checklist

- [ ] Kod derlenebiliyor
- [ ] Testler geçiyor
- [ ] Lint hataları yok
- [ ] Dokümantasyon güncellendi
- [ ] CHANGELOG.md güncellendi (major değişiklikler için)
- [ ] Screenshot eklendi (UI değişiklikleri için)

## 🐛 Hata Bildirimi

GitHub Issues kullanarak hata bildirin:

### Hata Raporu Şablonu

```markdown
**Hata Açıklaması**
Hatanın kısa açıklaması

**Tekrar Etme Adımları**
1. '...' gidin
2. '....' tıklayın
3. Aşağı kaydırın '....'
4. Hatayı görün

**Beklenen Davranış**
Ne olmasını bekliyordunuz

**Ekran Görüntüleri**
Varsa ekran görüntüleri ekleyin

**Ortam**
 - Cihaz: [örn. Pixel 6]
 - Android Versiyonu: [örn. Android 14]
 - Uygulama Versiyonu: [örn. 1.0.0]

**Ek Bilgi**
İlgili başka bilgi
```

## ✨ Özellik İstekleri

Yeni özellik önerileri için GitHub Issues kullanın:

### Özellik İsteği Şablonu

```markdown
**Özellik Açıklaması**
Özelliğin kısa açıklaması

**Problem**
Hangi problemi çözüyor?

**Önerilen Çözüm**
Nasıl çalışmasını öneriyorsunuz?

**Alternatifler**
Düşündüğünüz alternatif çözümler

**Ek Bilgi**
İlgili başka bilgi, mockup'lar, vb.
```

## 🎨 UI/UX Değişiklikleri

UI değişiklikleri için:

1. Material Design 3 guideline'larını takip edin
2. Hem açık hem koyu temada test edin
3. Farklı ekran boyutlarında test edin
4. Accessibility düşünün (kontrast, metin boyutu)
5. Before/After screenshot ekleyin

## 🧪 Test Yazma

### Unit Test Örneği

```kotlin
class ElectricalCalculatorTest {
    @Test
    fun `cable cross section calculation returns correct value`() {
        val result = ElectricalCalculator.calculateCableCrossSection(
            power = 3000.0,
            length = 25.0,
            voltage = 230.0,
            powerFactor = 0.85,
            phaseType = PhaseType.SINGLE_PHASE,
            cableType = CableType.NYM,
            installationType = InstallationType.IN_CONDUIT
        )
        
        assertTrue(result.isAcceptable)
        assertTrue(result.recommendedCrossSection.value >= 2.5)
    }
}
```

### UI Test Örneği

```kotlin
@Test
fun cableScreen_calculation_showsResult() {
    composeTestRule.setContent {
        TugisENHTheme {
            CableScreen()
        }
    }
    
    composeTestRule.onNodeWithText("Güç (W)").performTextInput("3000")
    composeTestRule.onNodeWithText("HESAPLA").performClick()
    composeTestRule.onNodeWithText("Önerilen Kesit").assertExists()
}
```

## 📚 Kaynak ve Referanslar

- [Android Developer Guide](https://developer.android.com)
- [Kotlin Documentation](https://kotlinlang.org/docs/)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Material Design 3](https://m3.material.io)

## 📞 İletişim

- GitHub Issues: Hata ve özellik istekleri için
- Email: [iletişim bilgisi]
- Discord: [varsa Discord linki]

## 📄 Lisans

Katkıda bulunduğunuz kod, projenin lisansı altında yayınlanacaktır.

---

**Teşekkürler!** 🎉

Katkılarınız tugisENH'yi daha iyi hale getirecek!

