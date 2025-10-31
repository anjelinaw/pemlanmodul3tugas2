# 🏥 Java Hospital Management System

Program ini adalah contoh sederhana penerapan **Object-Oriented Programming (OOP)** dalam bahasa **Java** yang menggambarkan hubungan antara **Doctor**, **Patient**, dan **Hospital**.  
Tujuannya adalah untuk menunjukkan konsep **enkapsulasi, komposisi, dan pemisahan tanggung jawab antar kelas**.

---

## 🧠 Deskripsi Kelas

### 1. `Doctor.java`
Kelas yang merepresentasikan data dokter, termasuk nama, ID, gaji, dan spesialisasi.  
Terdapat metode untuk menambahkan bonus, memperbarui spesialisasi, serta mencetak detail dokter.

**Fitur utama:**
- Enkapsulasi data dengan `private` attribute dan getter/setter.
- Perhitungan bonus otomatis berdasarkan konstanta `BONUS_RATE`.
- Output informasi dokter secara terformat.

---

### 2. `Patient.java`
Kelas yang menyimpan data pasien seperti nama, nomor rekam medis, penyakit, dan dokter penanggung jawab.

**Fitur utama:**
- Menampilkan detail lengkap pasien dan dokternya.
- Mengupdate penyakit dengan metode `updateDisease`.

---

### 3. `Hospital.java`
Kelas yang menyimpan informasi rumah sakit, termasuk nama, alamat, dan data pasien.

**Fitur utama:**
- Menampilkan detail rumah sakit sekaligus data pasien.
- Validasi jika data pasien belum tersedia.

---

### 4. `Main.java`
Kelas utama untuk menjalankan program.  
Di sini objek-objek `Doctor`, `Patient`, dan `Hospital` dibuat dan dihubungkan satu sama lain.

---

## ⚙️ Cara Menjalankan Program

1. Pastikan kamu sudah menginstal **Java JDK (minimal versi 8)**.
2. Simpan keempat file (`Doctor.java`, `Patient.java`, `Hospital.java`, `Main.java`) di dalam folder yang sama.
3. Buka terminal atau CMD di folder tersebut.
4. Jalankan perintah berikut:

   ```bash
   javac *.java
   java Main