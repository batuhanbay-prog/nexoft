# Telefon Rehberi Uygulaması

Modern Android telefon rehberi uygulaması - Email: ik@nexoftmobile.net developer iş başvurusu için geliştirildi.

## Özellikler

- **Kişi Yönetimi**: Yeni kişi ekleme, düzenleme ve silme
- **Arama Fonksiyonu**: İsim ve telefon numarasına göre arama
{{ ... }}
- **Telefon Rehberine Kaydetme**: Kişileri cihazın telefon rehberine kaydetme
- **Fotoğraf Yönetimi**: Kamera ve galeri ile profil fotoğrafı ekleme
- **Animasyonlar**: Lottie animasyonları ile kullanıcı deneyimi

## Teknik Detaylar

### Mimari
- **Clean Architecture** yapısı
- **MVVM Pattern** ile Jetpack Compose
- **Event-State** mantığı
- **Repository Pattern**

### Teknolojiler
- Kotlin
- Jetpack Compose
- Hilt (Dependency Injection)
- Room Database (Local Storage)
- Retrofit (Network)
- Lottie (Animasyonlar)
- Coil (Image Loading)
- Navigation Compose

### API Entegrasyonu
- Base URL: `http://146.59.52.68:11235/`
- REST API ile CRUD işlemleri
- Offline-first yaklaşım
- Cache yönetimi

## Proje Yapısı

```
app/
├── data/
│   ├── local/          # Room Database
│   ├── model/          # Data Models
│   ├── remote/         # API Services
│   └── repository/     # Repository Implementation
├── domain/
│   ├── repository/     # Repository Interface
│   └── usecase/        # Use Cases
├── presentation/
│   ├── add_contact/    # Yeni Kişi Ekleme
│   ├── contact_detail/ # Kişi Detayı
│   ├── contacts/       # Kişi Listesi
│   └── navigation/     # Navigation
├── di/                 # Hilt Modules
└── ui/theme/          # UI Theme
```

## Kurulum

1. Android Studio'da projeyi açın
2. Gradle sync yapın
3. Uygulamayı çalıştırın

## API Kullanımı

Uygulama aşağıdaki endpoint'leri kullanır:
- `GET /api/GetAll` - Tüm kişileri getir
- `POST /api/Create` - Yeni kişi oluştur
- `PUT /api/Update/{id}` - Kişi güncelle
- `DELETE /api/Delete/{id}` - Kişi sil
- `GET /api/Search?query=` - Kişi ara

## Özellik Detayları

### Kişi Ekleme Flow
1. Empty state'de "Create New Contact" butonu
2. Form doldurma (Ad, Soyad, Telefon)
3. Fotoğraf ekleme (Kamera/Galeri)
4. Başarılı kayıt animasyonu
5. Güncellenmiş liste

### Düzenleme Flow
1. Kişi detay sayfası
2. Edit menüsü (Düzenle/Sil)
3. Form düzenleme
4. Fotoğraf değiştirme
5. Başarı mesajı

### Silme Flow
1. Sil butonu
2. Onay diyalogu
3. Silme işlemi
4. Başarı mesajı

### Arama Flow
1. Arama çubuğu
2. Arama geçmişi
3. Sonuçlar
4. "Sonuç bulunamadı" durumu

## UI/UX

- iOS tarzı tasarım
- Figma tasarımına %100 uyumlu
- Responsive layout
- Modern Material Design 3
- Smooth animasyonlar

## Performans

- Offline-first yaklaşım
- Veritabanı cache
- Lazy loading
- Image optimization
- Memory-efficient

## Test

```bash
./gradlew test
./gradlew connectedAndroidTest
```

## Build

```bash
./gradlew assembleRelease
```

---

**Geliştiren:** Batuhan  
**Tarih:** Ekim 2025
**Firma:** Nexoft Mobile  
**Pozisyon:** Android Developer
