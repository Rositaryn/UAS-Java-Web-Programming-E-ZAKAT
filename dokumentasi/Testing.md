# Rencana pengujian black-box
Semua hasil runtime berikut belum diuji. Isi kolom aktual setelah menjalankan aplikasi.
| Kasus | Langkah | Harapan | Aktual |
|---|---|---|---|
| Login admin | admin/admin123 | Dashboard admin | Belum diuji |
| Login salah | password salah | Pesan gagal | Belum diuji |
| Registrasi | username unik, password >=8 | Akun muzakki | Belum diuji |
| Akses ilegal | muzakki buka app?page=mustahik | HTTP 403 | Belum diuji |
| Fitrah | 2 jiwa tarif 45000 | Rp90000 PENDING | Belum diuji |
| Nisab | maal di bawah nisab | Ditolak | Belum diuji |
| Verifikasi | admin pilih ID pending | VERIFIED | Belum diuji |
| Mustahik | tambah, edit, hapus tanpa relasi | Data berubah | Belum diuji |
| Penyaluran | melebihi saldo | Ditolak | Belum diuji |
| Penyaluran valid | nominal <= saldo | Tercatat | Belum diuji |
| Riwayat pribadi | login akun berbeda | Hanya transaksi sendiri | Belum diuji |
| CSV/cetak | klik tombol | File CSV / dialog cetak | Belum diuji |
| Persistensi | restart server | Data tetap | Belum diuji |
| Logout | klik keluar | Kembali login | Belum diuji |
