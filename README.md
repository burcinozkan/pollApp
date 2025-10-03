# PollApp

PollApp, kullanıcıların anket oluşturmasına, seçenek eklemesine ve oy vermesine imkan sağlayan  bir **Spring Boot + Thymeleaf + JPA** uygulamasıdır.

---

##  Özellikler
- Anket oluşturma (Poll)
- Dinamik seçenek ekleme (Option)
- Oy kullanma
- Toplam oy sayısını görme
- MySQL veritabanı entegrasyonu
- Thymeleaf ile basit UI

---

##  Kullanılan Teknolojiler
- **Java 17+**
- **Spring Boot**
  - Spring Web
  - Spring Data JPA (Hibernate)
  - Spring Validation
  - Spring DevTools
- **Thymeleaf**
- **MySQL**
- **Lombok**

---

##  Proje Yapısı
```

pollapp/
├─ src/main/java/com/poll/pollapp/
│ ├─ controller/ # Controller sınıfları
│ ├─ model/ # JPA Entity’ler
│ ├─ repository/ # JPA Repository interface’leri
│ ├─ service/ # Business logic
│ └─ PollappApplication.java
│
├─ src/main/resources/
│ ├─ templates/ # Thymeleaf HTML sayfaları
│ ├─ static/ # CSS, JS
│ └─ application.properties
│
└─ pom.xml # Maven bağımlılıkları
