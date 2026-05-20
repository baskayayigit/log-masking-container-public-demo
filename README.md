# Docker Tabanli KVKK Uyumlu Log Isleme ve Donusturme Sistemi

Bu proje, banka senaryosuna uygun sahte loglar ureten bir Docker servisi, bu loglari KVKK uyumlu sekilde isleyen bir Spring Boot servisi ve sonuclari gosteren bir web arayuzunden olusur.

## Sistem Mimarisi

- `producer-service`: Web arayuzunden girilen adet kadar logu manuel olarak uretir. Docker Compose varsayilaninda otomatik uretim kapali gelir.
- `processor-service`: Ham loglari alir, bellekte saklar, filtreler, KVKK kontrolunden gecirir, anonimlestirir, zenginlestirir, siniflandirir ve farkli formatlara donusturur.
- `frontend-service`: Dashboard, Raw Logs, Processed Logs, Format Output ve Performance sayfalarini sunar.

Producer servisi kapansa bile processor ve frontend calismaya devam eder. Producer log gonderemezse kendi icinde hata basar ve tekrar denemeyi surdurur.

## Docker ile Calistirma

```bash
docker compose up --build
```

Web arayuzu:

```text
http://localhost:3000
```

Manuel log uretimi icin web arayuzunde `Islenmis Loglar` ekranina girin, kutuya adet yazin ve `Log Uret` butonuna basin. Ornegin `896` yazildiginda istek 1. konteyner olan `producer-service`e gider, producer 896 log uretir ve processor servisine yollar.

Processor API:

```text
http://localhost:8080/api/health
```

## Kullanilan Tasarim Kaliplari

1. Chain of Responsibility
   - Paket: `com.example.processor.chain`
   - Hat: `FilteringHandler -> KvkkValidationHandler -> AnonymizationHandler -> EnrichmentHandler -> ClassificationHandler`

2. Strategy Pattern
   - Paket: `com.example.processor.formatter`
   - Siniflar: `JsonLogFormatter`, `CsvLogFormatter`, `HtmlLogFormatter`

3. Factory Pattern
   - Paket: `com.example.processor.factory`
   - Sinif: `FormatterFactory`
   - Kullanici secimine gore JSON, CSV veya HTML formatter nesnesi uretir.

## KVKK Anonimlestirme Mantigi

- TC kimlik numarasi tam saklanmaz: `19612345645 -> 196*****45`
- E-posta maskelenir: `ali@gmail.com -> a***@gmail.com`
- IP adresi kismen maskelenir: `192.168.1.25 -> 192.168.*.*`
- Ayni kullaniciyi takip edebilmek icin TC uzerinden SHA-256 ile `anonUserId` uretilir.

## Filtreleme

- `DEBUG` seviyesindeki loglar kaydedilmez.
- `heartbeat` eventleri onemsiz kabul edilerek filtrelenir.
- Eksik veya bozuk loglar `ERROR` kategorisiyle isaretlenir.

## Performans Karsilastirmasi

Performance sayfasi 50.000 log icin iki modu olcer:

- Optimize mod acik: Gereksiz loglar erken filtrelenir.
- Optimize mod kapali: Loglar tam hatta daha gec filtrelenir.

Sonuc tablo halinde milisaniye ve saniye olarak gosterilir.
