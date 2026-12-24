# E-ZAKAT | UAS Java Web Programming

## Jalankan di Windows melalui VS Code
1. Ekstrak ZIP, buka folder E-ZAKAT (yang berisi pom.xml) melalui File > Open Folder.
2. Pastikan JDK 21 dan JAVA_HOME sudah aktif. Internet diperlukan pada peluncuran pertama untuk Maven dan dependency.
3. Tekan Ctrl+Shift+B, pilih Run E-ZAKAT bila diminta. Task menjalankan run.ps1, mengunduh Maven lokal dan memulai embedded Tomcat. Tidak perlu XAMPP, SQLite CLI, Maven global atau instalasi Tomcat terpisah.
4. Tunggu pesan E-ZAKAT, buka http://localhost:8080/ezakat/app di browser.
5. Hentikan dengan Ctrl+C di terminal. Data tetap ada di database/ezakat.db.

Alternatif terminal: `powershell -NoProfile -ExecutionPolicy Bypass -File .\run.ps1`.
Jika port 8080 digunakan, hentikan server lain atau ubah port di Main.java dan URL. Jika unduhan gagal, periksa internet/proxy. Jangan menjalankan dengan Live Server.

## Akun demo
Admin: admin / admin123. Muzakki: ahmad / warga123. Gunakan data fiktif. Registrasi membuat akun muzakki saja. Jangan publikasikan aplikasi demo dengan akun bawaan.

## Demonstrasi
Login muzakki, pilih Fitrah, isi 2 jiwa dan referensi DEMO-001, ajukan pembayaran. Logout, login admin, buka Verifikasi Pembayaran dan masukkan ID transaksi untuk verifikasi. Tambah mustahik, salurkan sebagian saldo, lihat laporan penerimaan dan tabel penyaluran. Login muzakki kembali, lihat status dan cetak riwayat. CSV dan cetak PDF tersedia melalui browser.

## Teknologi dan batasan
Java 21, embedded Tomcat 10.1, Servlet, JSP, JSTL, JDBC SQLite, HTML/CSS/JS lokal. MVC sederhana: App controller, DB akses data, JSP view. Pembayaran simulasi dengan referensi teks, bukan transfer nyata atau unggah bukti. Cetak riwayat bukan kuitansi individual resmi. Tarif/nisab awal hanya contoh, bukan fatwa. Jenis zakat tetap tiga dengan pengaturan tarif/nisab; tidak ada CRUD jenis penuh. Tidak memakai Bootstrap, grafik, atau Maven Wrapper resmi; skrip bootstrap Maven lokal menggantikannya. Tidak untuk produksi.

## Status verifikasi versi perbaikan
Perbaikan HTTP 500 JSTL: peluncuran JVM terpisah dengan classpath nyata, dependency API JSTL eksplisit, serta penempatan JAR JSTL pada WEB-INF/lib di direktori deployment. Build dan runtime belum dapat diuji karena Maven Central tidak dapat diakses dari lingkungan pembuatan. Pengujian pada Windows tetap diperlukan. Jangan mengklaim hasil uji yang belum dilakukan.
