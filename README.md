# Sales Tracker App

Aplikasi Android untuk mencatat dan melacak penjualan harian dengan fitur lengkap.

## Fitur Utama

✅ **Input Penjualan** - Tambahkan data penjualan dengan nama produk, jumlah, harga, dan tanggal
✅ **Edit & Hapus** - Kelola data penjualan yang sudah dicatat
✅ **Laporan Penjualan** - Lihat total penjualan, rata-rata, dan statistik lainnya
✅ **Database Lokal** - Data tersimpan aman di perangkat menggunakan Room Database
✅ **Material Design** - Interface yang modern dan user-friendly
✅ **Catatan** - Tambahkan catatan untuk setiap penjualan

## Teknologi

- **Kotlin** - Bahasa pemrograman
- **Android Studio** - IDE Development
- **Room Database** - Database lokal
- **MVVM Architecture** - Arsitektur aplikasi
- **LiveData** - Untuk reactive programming
- **Coroutines** - Untuk operasi asynchronous
- **Material Design** - UI Components

## Struktur Project

```
app/
├── src/main/
│   ├── kotlin/com/example/salestracker/
│   │   ├── MainActivity.kt
│   │   ├── AddSaleActivity.kt
│   │   ├── EditSaleActivity.kt
│   │   ├── ReportActivity.kt
│   │   ├── Sale.kt (Data Model)
│   │   ├── database/
│   │   │   ├── SaleDatabase.kt
│   │   │   └── SaleDao.kt
│   │   ├── viewmodel/
│   │   │   └── SaleViewModel.kt
│   │   └── adapter/
│   │       └── SaleAdapter.kt
│   └── res/
│       ├── layout/
│       ├── menu/
│       ├── values/
│       └── ...
└── build.gradle
```

## Cara Menggunakan

1. Clone repository
2. Buka di Android Studio
3. Build dan run aplikasi
4. Gunakan tombol "+" untuk menambah penjualan baru
5. Klik pada item penjualan untuk edit atau hapus
6. Akses laporan dari menu utama

## Requirements

- Android 7.0+ (API 24)
- Android Studio 2022.1 atau lebih tinggi
- Java 8

## Author

Developed by ishak098

## License

MIT License
