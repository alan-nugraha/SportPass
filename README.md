# SportPass

Aplikasi Android sederhana untuk peminjaman alat olahraga di pos peminjaman (sepeda, raket, bola, dll.).
Dibuat untuk UTS Pemrograman Bergerak (IF702). Bahasa Java dengan layout XML.

## Akun

| Username | Password | Status | Nama          |
|----------|----------|--------|---------------|
| `admin` | `admin123` | Admin | Alan Nugraha  |
| `user` | `user123` | User | Dimas Saputra |

Login hanya berhasil bila username, password, dan **status** cocok.

## Alur

```
Splash (3 detik) → Login ⇄ Register
                    ↓
                Dashboard ── Beranda | Alat | Peminjaman (Fragment)
                    ↓ Logout
                  Login
```

## Hak akses

| Fitur | Admin | User |
|-------|:-----:|:----:|
| Beranda: nama + status | ✓ | ✓ |
| Katalog alat & pinjam | – | ✓ |
| Kelola stok alat (+/−) | ✓ | – |
| Data peminjaman | semua | milik sendiri |
| Konfirmasi pengembalian | ✓ | – |
| Laporan, Stok Menipis, Pengunjung | ✓ | – |
| Bantuan | ✓ | ✓ |

Aturan bisnis: biaya per jam dibulatkan ke atas (minimal 1 jam); unit yang sedang dipinjam tidak bisa dikurangi dari stok.

## Struktur

```
app/src/main/java/com/example/sportpass/
├── SplashActivity, LoginActivity, RegisterActivity, DashboardActivity
├── HomeFragment, EquipmentFragment, RentalsFragment
├── EquipmentAdapter, RentalAdapter      (RecyclerView)
├── Accounts, Equipment, Rental, SportPassData   (data di memori)
└── SystemBars                           (edge-to-edge + insets)
```

## Menjalankan

Buka folder ini di Android Studio lalu Run. Atau lewat terminal:

```bash
./gradlew assembleDebug        # APK: app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest    # unit test (AccountsTest, SportPassDataTest)
```

Teknologi: Java 11, AndroidX, Material Components 3, RecyclerView, minSdk 26, targetSdk 36.
