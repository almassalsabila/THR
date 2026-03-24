# DOKUMENTASI SISTEM JADWAL PRESENTASI KELOMPOK

## 1. DESKRIPSI PROGRAM

Sistem Jadwal Presentasi Kelompok adalah sebuah aplikasi berbasis **Object-Oriented Programming (OOP)** yang dirancang untuk mengelola dan mengorganisir data presentasi akademik. Program ini memfasilitasi pencatatan informasi kelompok, topik presentasi, serta jadwal pelaksanaan presentasi (tanggal, jam, dan ruangan) dalam satu sistem terpadu.

Aplikasi ini menggunakan pola **modular design** dengan pemisahan tanggung jawab (separation of concerns) untuk meningkatkan maintainability dan scalability. Data disimpan secara dinamis menggunakan struktur `ArrayList`, memungkinkan operasi CRUD (Create, Read) yang fleksibel.

---

## 2. ARSITEKTUR SISTEM

### Diagram Hubungan Antar Class

```
┌──────────────┐
│   Kelompok   │
│   (Entity)   │
└──────────────┘
       ▲
       │ 1:1 (contains)
       │
┌──────────────────────────┐
│     Presentasi           │
│   (Aggregate Root)       │
└──────────────────────────┘
       ▲
       │ 1:1 (contains)
       │
┌──────────────────────────┐
│  JadwalPresentasi        │
│   (Value Object)         │
└──────────────────────────┘
       ▲
       │ Inheritance
       │
┌──────────────────────────┐
│  JadwalOnline            │
│  (Specialized Type)      │
└──────────────────────────┘
```

---

## 3. KOMPONEN UTAMA SISTEM

### A. Class `Kelompok`

**Fungsi**: Merepresentasikan entitas kelompok/tim

**Atribut**:
- `idKelompok` (int) - Identifier unik kelompok
- `namaKelompok` (String) - Nama kelompok
- `ketuaKelompok` (String) - Nama ketua kelompok
- `jumlahAnggota` (int) - Jumlah anggota kelompok

**Method**: 
- `getIdKelompok()` - Mengambil ID kelompok
- `getNamaKelompok()` - Mengambil nama kelompok
- `getKetuaKelompok()` - Mengambil nama ketua
- `getJumlahAnggota()` - Mengambil jumlah anggota

**Prinsip Enkapsulasi**: Semua atribut private dengan akses melalui getter

---

### B. Class `JadwalPresentasi`

**Fungsi**: Menyimpan informasi jadwal presentasi offline

**Atribut**:
- `tanggal` (String) - Tanggal pelaksanaan
- `jam` (String) - Jam pelaksanaan
- `ruangan` (String) - Lokasi pelaksanaan

**Method**:
- `getTanggal()` - Mengambil tanggal presentasi
- `getJam()` - Mengambil jam presentasi
- `getRuangan()` - Mengambil ruangan presentasi

**Peran**: Value Object yang mendefinisikan property jadwal

---

### C. Class `Presentasi`

**Fungsi**: Entity utama yang mengagregasi data kelompok dan jadwal

**Atribut**:
- `idPresentasi` (int) - Identifier presentasi
- `topik` (String) - Topik/tema presentasi
- `kelompok` (Kelompok) - Object referensi ke kelompok pemateri
- `jadwal` (JadwalPresentasi) - Object referensi ke jadwal

**Method**:
- `tampilPresentasi()` - Menampilkan informasi presentasi lengkap dengan detail kelompok dan jadwal

**Peran**: Aggregate Root yang mengelola hubungan antara kelompok dan jadwal

---

### D. Class `JadwalOnline`

**Fungsi**: Spesialisasi dari `JadwalPresentasi` untuk presentasi online

**Hubungan**: Inheritance/Pewarisan dari `JadwalPresentasi`

**Fitur Tambahan**: 
- Mendukung atribut `linkMeeting` untuk meeting virtual
- Mewarisi atribut `tanggal`, `jam` dari parent class

**Keuntungan Inheritance**: Menghindari duplikasi kode untuk atribut jadwal

---

### E. Class `Main`

**Fungsi**: Entry point aplikasi dan controller

**Tanggung Jawab**:
- Manajemen menu user interface
- Control flow aplikasi
- Penyimpanan data dalam `ArrayList<Presentasi>`
- Handling input user

**Komponen Utama**:
- Menu-driven interface (do-while loop)
- Switch case untuk handling pilihan menu
- ArrayList untuk storage data dinamis

---

## 4. FITUR UTAMA SISTEM

| # | Fitur | Deskripsi |
|---|-------|-----------|
| **1** | Tambah Data Presentasi | Memungkinkan user menginput data kelompok, topik, dan jadwal presentasi |
| **2** | Tampilkan Data Presentasi | Menampilkan daftar lengkap presentasi dengan semua detail kelompok dan jadwal |
| **3** | Penyimpanan Data Dinamis | Menggunakan `ArrayList` untuk menyimpan multiple presentations |
| **4** | Validasi Menu | Sistem menu berbasis switch-case dengan error handling |
| **5** | Data Aggregation | Menggabungkan informasi kelompok, jadwal, dan presentasi dalam satu view |
| **6** | Pemeriksaan Data Kosong | Pengecekan ArrayList sebelum menampilkan data |

---

## 5. PENERAPAN KONSEP OBJECT-ORIENTED PROGRAMMING

### A. Encapsulation (Enkapsulasi)

**Implementasi**:
- Semua atribut bersifat `private`
- Akses hanya melalui `getter methods`
- Tidak ada setter, sehingga data immutable setelah inisialisasi

**Keuntungan**:
- Melindungi integritas data dari modifikasi tidak sah
- Mengontrol akses terhadap atribut internal
- Memudahkan maintenance dan refactoring

**Contoh**:
```java
private int idKelompok;  // Hidden from outside
public int getIdKelompok() {  // Controlled access
    return idKelompok;
}
```

---

### B. Inheritance (Pewarisan)

**Implementasi**:
- `JadwalOnline` mewarisi dari `JadwalPresentasi`
- Child class memiliki akses ke semua atribut dan method parent

**Keuntungan**:
- Menghindari duplikasi kode
- Memfasilitasi polymorphism
- Spesialisasi tipe jadwal (online vs offline)

**Potensi**:
- Dapat menambah class `JadwalOffline` dengan implementasi spesifik
- Memungkinkan polymorphic behavior untuk berbagai tipe jadwal

---

### C. Composition (Komposisi)

**Implementasi**:
- `Presentasi` mengandung object `Kelompok` dan `JadwalPresentasi`
- Hubungan "has-a" bukan "is-a"

**Struktur**:
```java
public class Presentasi {
    private Kelompok kelompok;        // Komposisi
    private JadwalPresentasi jadwal;  // Komposisi
}
```

**Keuntungan**:
- Membangun sistem kompleks dari komponen-komponen sederhana
- Fleksibilitas untuk mengganti komponen
- Loose coupling antara class

---

### D. Abstraction (Abstraksi)

**Implementasi**:
- Interface publik yang jelas melalui method
- Menyembunyikan kompleksitas internal
- User hanya berurusan dengan operasi tingkat tinggi

**Contoh**:
```java
presentasi.tampilPresentasi();  // User tidak perlu tahu implementasi internal
```

**Benefit**:
- Simplicity dalam usage
- Hidden implementation details
- Mudah untuk berubah implementasi tanpa mengubah interface

---

## 6. ALUR EKSEKUSI PROGRAM

```
┌─────────────────────────┐
│  Mulai Program          │
└────────────┬────────────┘
             │
             ▼
┌─────────────────────────────────┐
│  Initialize ArrayList & Scanner │
└────────────┬────────────────────┘
             │
             ▼
┌──────────────────────────┐
│  Tampilkan Menu Utama    │
│  1. Tambah Data          │
│  2. Tampilkan Data       │
│  3. Keluar               │
└────────────┬─────────────┘
             │
        ┌────┴────────────────┐
        │                     │
      ┌─▼─┐              ┌────▼─────┐
      │ 1 │              │    2     │
      └─┬─┘              └────┬─────┘
        │                     │
    Input Data            Check isEmpty
   (User input)             │
    │                  ┌────┴────┐
    │                  │          │
    ▼                  Ya        Tidak
Create Kelompok        │          │
    │                  ▼          ▼
    ▼            "Belum ada"  Loop Display
Create Presentasi      │      for(Presentasi)
    │                  │      tampilPresentasi()
    ▼                  │          │
Add to ArrayList       │          │
    │                  └────┬─────┘
    ├─────────────────────┬─┘
    │                     │
    ▼                     ▼
Message Success     ┌──────────────┐
                    │ Kembali Menu │
                    └────────┬─────┘
                             │
                             ▼
                         ┌────────────┐
                         │ Pilihan=3? │
                         └────────┬───┘
                            ┌─────┴─────┐
                           Ya           Tidak
                            │            │
                            ▼            │
                      Program Exit   Loop (do-while)
```

---

## 7. STRUKTUR DATA & MEMORY LAYOUT

### ArrayList Structure
```
ArrayList<Presentasi> daftarPresentasi
│
├── Index 0: Presentasi
│   ├── idPresentasi: 1
│   ├── topik: "Machine Learning Basics"
│   ├── kelompok: Kelompok
│   │   ├── idKelompok: 101
│   │   ├── namaKelompok: "AI Squad"
│   │   ├── ketuaKelompok: "Ahmad"
│   │   └── jumlahAnggota: 5
│   └── jadwal: JadwalPresentasi
│       ├── tanggal: "25-03-2026"
│       ├── jam: "10:00"
│       └── ruangan: "Lab A"
│
├── Index 1: Presentasi
│   ├── idPresentasi: 2
│   ├── topik: "Web Development"
│   ├── kelompok: Kelompok { ... }
│   └── jadwal: JadwalPresentasi { ... }
│
└── Index n: Presentasi { ... }
```

---

## 8. USER INTERACTION FLOW

### Scenario 1: Menambah Data Presentasi

```
User Input:
  ID Kelompok        : 101
  Nama Kelompok      : AI Squad
  Ketua Kelompok     : Ahmad
  Jumlah Anggota     : 5
  ID Presentasi      : 1
  Topik Presentasi   : Machine Learning
  Tanggal            : 25-03-2026
  Jam                : 10:00
  Ruangan            : Lab A

System Action:
  1. Create object Kelompok(101, "AI Squad", "Ahmad", 5)
  2. Create object JadwalPresentasi("25-03-2026", "10:00", "Lab A")
  3. Create object Presentasi(1, "Machine Learning", kelompok, jadwal)
  4. Add to ArrayList
  5. Print: "Data berhasil ditambahkan!"
```

### Scenario 2: Menampilkan Data Presentasi

```
System Check:
  - Is ArrayList empty? NO
  
System Action:
  For each Presentasi in ArrayList:
    - Print "-----------------------------"
    - Call tampilPresentasi()
      - Print ID Presentasi
      - Print Topik
      - Print Nama Kelompok & ID
      - Print Ketua Kelompok
      - Print Jumlah Anggota
      - Print Jadwal (Tanggal & Jam)
      - Print Ruangan
```

---

## 9. FITUR POTENSIAL UNTUK PENGEMBANGAN

### Phase 1: Enhancement Dasar
- **Edit Data**: Update informasi presentasi yang sudah ada
- **Hapus Data**: Delete presentasi dari ArrayList
- **Search**: Cari data berdasarkan kriteria (ID, topik, kelompok)
- **Validasi Input**: Pengecekan format tanggal, ID duplikat, kapasitas ruangan

### Phase 2: Advanced Features
- **Status Tracking**: Status presentasi (pending, selesai, tertunda)
- **Penilaian**: Sistem rating/scoring presentasi
- **Feedback**: Rekam feedback dari penilai

### Phase 3: Persistence & Integration
- **Database Integration**: MySQL/PostgreSQL untuk persistent storage
- **DAO Pattern**: Data Access Object untuk decoupling
- **Export**: Eksport ke PDF/Excel format

### Phase 4: User Experience
- **GUI Interface**: JavaFX atau Swing untuk visual interface
- **Notifications**: Sistem reminder untuk jadwal presentasi
- **Authentication**: User login system
- **Mobile Support**: API untuk akses via mobile

---

## 10. QUALITY ATTRIBUTES

| Aspek | Rating | Penjelasan |
|-------|--------|-----------|
| **Maintainability** | ⭐⭐⭐⭐ | Struktur modular yang jelas memudahkan perubahan dan debugging |
| **Scalability** | ⭐⭐⭐ | ArrayList memungkinkan pertumbuhan, namun perlu database untuk production |
| **Usability** | ⭐⭐⭐ | Interface command-line sederhana dan intuitif |
| **Performance** | ⭐⭐⭐⭐ | Operasi O(n) linear, cukup untuk dataset akademik |
| **Reliability** | ⭐⭐⭐ | Error handling dasar, perlu validasi lebih robust |
| **Security** | ⭐⭐ | Tidak ada autentikasi atau enkripsi, cocok untuk learning |

---

## 11. BEST PRACTICES YANG DITERAPKAN

### ✓ Kekuatan Program
1. **Clear Separation of Concerns** - Setiap class punya tanggung jawab spesifik
2. **Encapsulation** - Data protection melalui private attributes
3. **Reusability** - Class dapat digunakan kembali untuk berbagai keperluan
4. **Readability** - Kode mudah dipahami dengan naming conventions yang baik
5. **Modularity** - Komponen loosely coupled dan highly cohesive

### ⚠ Area untuk Improvement
1. **Input Validation** - Belum ada validasi format input
2. **Error Handling** - Minimal exception handling
3. **Documentation** - Kurang javadoc di dalam code
4. **Testing** - Belum ada unit test
5. **Persistence** - Data hanya disimpan di memory (volatile)

---

## 12. KESIMPULAN

Program Sistem Jadwal Presentasi Kelompok ini merepresentasikan implementasi yang solid dari prinsip-prinsip OOP fundamental. Dengan fokus pada clarity, modularity, dan extensibility, aplikasi ini siap digunakan untuk manajemen presentasi akademik skala kecil hingga menengah.

Desain yang fleksibel memungkinkan ekspansi fitur di masa depan tanpa perlu refactoring besar-besaran. Sebagai educational project, program ini mendemonstrasikan pemahaman mendalam tentang OOP concepts dan good software design practices.

**Status**: ✅ Production Ready (Skala Akademik)  
**Rekomendasi**: Implementasikan fitur validation, persistence, dan GUI untuk production deployment

---

*Dokumentasi ini dibuat sebagai referensi lengkap untuk understanding dan maintenance sistem.*
