# Rancangan UI dan arsitektur
Palet: hijau gelap #123f34, emerald #167354, emas #e8c77e, latar #f2f6f3. CSS lokal, responsif.

## Wireframe
```
LOGIN                         DASHBOARD
+------------------+          +---------+--------------------+
| E-ZAKAT          |          | Logo    | Salam / pengguna   |
| Username         |          | Sidebar | Banner             |
| Password         |          | Menu    | Kartu statistik    |
| [Lanjut]         |          | Keluar  | Konten / tabel     |
| Daftar           |          +---------+--------------------+
+------------------+
```
Halaman master: formulir di atas, tabel di bawah, cari/cetak/CSV. Halaman bayar: jenis, dasar hitung, estimasi, referensi, tombol ajukan. Halaman riwayat: tabel status. Navigasi berbeda menurut role.

## Arsitektur
Browser -> Servlet App -> DB (JDBC) -> SQLite; App -> JSP/JSTL -> Browser. HttpSession menyimpan role dan identitas. POST mengubah data, GET membaca data.
## ERD logis
users 1:N payments; jenis 1:N payments; mustahik 1:N distributions. Saldo = total VERIFIED - total distributions. Skema dibuat oleh DB.init().
