# Product Requirements Document — E-ZAKAT
## Latar belakang
Administrasi zakat manual menyulitkan pencatatan penerimaan, status pembayaran dan penyaluran. E-ZAKAT mengadaptasi pola login dua peran, dashboard dan CRUD dari prototipe IPL Warga, dengan penyimpanan server.
## Tujuan dan pengguna
Admin mengelola muzakki, mustahik, aturan, verifikasi, penyaluran dan laporan. Muzakki mendaftar, masuk, menghitung zakat, mengajukan pembayaran simulasi dan melihat riwayat sendiri.
## Kebutuhan dan kriteria penerimaan
- Autentikasi: akun valid masuk sesuai peran; password salah ditolak; logout mengakhiri sesi.
- Data master: admin dapat tambah, lihat, ubah nama dan hapus muzakki serta CRUD mustahik; data berelasi tidak dapat dihapus.
- Aturan: tiga jenis tetap, tarif dan nisab dapat diubah admin.
- Pembayaran: hitung di server; fitrah = jiwa x tarif, lainnya = dasar x tarif basis poin / 10000 setelah memenuhi nisab; status awal PENDING.
- Verifikasi: admin mengubah PENDING menjadi VERIFIED atau REJECTED; muzakki hanya melihat transaksi sendiri.
- Penyaluran: nominal positif dan tidak melampaui saldo terverifikasi.
- Laporan: tabel penerimaan dan penyaluran, pencarian, CSV, cetak browser.
## Nonfungsional
Berjalan lokal pada JDK 21, UI responsif, password PBKDF2 dengan salt, prepared statement, sesi dan token CSRF, data persisten SQLite. Internet awal untuk dependency. Bukan layanan zakat nyata.
## Di luar cakupan
Payment gateway, unggah bukti, kuitansi resmi, notifikasi, deployment publik, aturan fikih komprehensif.
