# 💳 Sistem Pembayaran Digital (E-Wallet & Kartu Kredit)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![BlueJ](https://img.shields.io/badge/BlueJ-253494?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Selesai-success?style=for-the-badge)

Selamat datang di repositori **Sistem Pembayaran Digital**! 🚀
Proyek ini adalah simulasi sistem pembayaran berbasis **Object-Oriented Programming (OOP)** menggunakan bahasa Java. Proyek ini memodelkan berbagai metode pembayaran seperti Kartu Kredit dan Dompet Digital (E-Wallet) dengan aturan bisnis (business rules) masing-masing.

---

## 🌟 Tentang Proyek

Sistem ini mendemonstrasikan konsep dasar polymorphism, inheritance, dan encapsulation dalam pemrograman berorientasi objek. Program ini memproses transaksi dan memvalidasi kecukupan saldo (misalnya: _E-Wallet_ tidak mengizinkan saldo negatif, sementara _Kartu Kredit_ mengizinkannya sebagai limit tagihan).

## 🛠️ Teknologi yang Digunakan

- **Bahasa Pemrograman:** Java ☕
- **Paradigma:** Object-Oriented Programming (OOP) 🧩
- **Environment / IDE:** BlueJ 💻

## ✨ Fitur Utama

- ✔️ **Simulasi Kartu Kredit:** Memproses pembayaran meskipun melebihi saldo awal (akumulasi tagihan hutang).
- ✔️ **Simulasi E-Wallet:** Membatasi transaksi agar saldo tidak pernah bernilai negatif (pembayaran ditolak jika saldo tidak mencukupi).
- ✔️ **Pencetakan Resi:** Menghasilkan informasi detail (_receipt_) dari setiap metode pembayaran dan transaksi yang dilakukan.
- ✔️ **Struktur Modular:** Mudah dikembangkan jika ingin menambahkan metode pembayaran lain (seperti Transfer Bank, Qris, dll).

## 📁 Struktur Class (OOP)

Proyek ini dibangun menggunakan beberapa entitas utama:

1.  **`Main.java`** 🏁: Entry point aplikasi untuk mendemonstrasikan proses pembayaran.
2.  **`MetodePembayaran.java`** 💳: _Superclass_ atau _Interface_ yang menaungi fungsionalitas dasar pembayaran.
3.  **`Ewallet.java`** 📱: _Subclass_ pengelola pembayaran via dompet digital (memiliki validasi saldo).
4.  **`KartuKredit.java`** 💳: _Subclass_ pengelola pembayaran via kartu kredit (bisa menjadi negatif/hutang).
5.  **`InformasiPembayaran.java`** 🧾: Menangani data terkait logging dan struk (resi) pembayaran.

## 🚀 Cara Menjalankan

### Melalui BlueJ

1. Buka aplikasi **BlueJ**.
2. Pilih `Project` -> `Open Project...` dan arahkan ke folder proyek ini.
3. Klik kanan pada class `Main`.
4. Pilih `void main(String[] args)`.
5. Hasil transaksi akan ditampilkan di _Terminal Window_.

### Melalui Terminal / Command Prompt

1. Buka terminal dan arahkan ke direktori proyek:
   ```bash
   cd path/to/dompet_digital
   ```
2. Kompilasi semua file Java:
   ```bash
   javac *.java
   ```
3. Jalankan class Main:
   ```bash
   java Main
   ```

---

## 📬 Kontak

Jika Anda tertarik dengan proyek ini atau ingin berdiskusi lebih lanjut, silakan hubungi saya:

- 💼 **LinkedIn:** [Profil LinkedIn Anda](#)
- 📧 **Email:** [email.anda@domain.com](mailto:email.anda@domain.com)
- 🐙 **GitHub:** [UsernameGitHub](https://github.com/UsernameGitHub)

---

_Dibuat dengan ❤️ sebagai bagian dari portofolio pemrograman berorientasi objek._
