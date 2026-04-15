# Sistem Pakar Infeksi Gastrointestinal (Java Console)

Aplikasi ini adalah sistem pakar berbasis console untuk membantu diagnosis awal infeksi gastrointestinal menggunakan dua pendekatan:

1. **Rule-Based (Aturan Ketat / Boolean)**
2. **Weighted (Persentase / Probabilistik)**

## Struktur Proyek

- `src/Main.java` → Entry point aplikasi + alur tanya jawab 3 fase
- `src/PatientData.java` → Model data gejala (19 input dasar)
- `src/RuleBasedEngine.java` → Mesin inferensi aturan ketat
- `src/WeightedEngine.java` → Mesin inferensi berbobot (threshold 70%)
- `app_plan.md` → Rencana aplikasi
- `expert_system_map.md` → Peta rule base symptom → intermediate → final diagnosis

## Prasyarat

- Java JDK 8+ (disarankan 11 atau lebih baru)
- Terminal / Command Prompt

Cek versi Java:

```bash
java -version
javac -version
```

## Cara Compile

Dari folder root project, jalankan:

```bash
javac src/*.java
```

## Cara Menjalankan

```bash
java -cp src Main
```

## Alur Penggunaan

Aplikasi akan menanyakan gejala dalam 3 fase:

1. **Fase 1 – Gejala Pencernaan**
2. **Fase 2 – Kondisi Fisik Umum**
3. **Fase 3 – Riwayat Konsumsi Makanan**

Jawaban yang diterima:

- `Y` / `YA` untuk Ya
- `N` / `TIDAK` untuk Tidak

Setelah semua pertanyaan selesai, aplikasi menampilkan:

- **Hasil menurut aturan ketat**
- **Hasil menurut probabilitas (berdasarkan bobot)**

## Contoh Sesi Singkat

```text
=== Sistem Pakar Infeksi Gastrointestinal ===
Jawab setiap pertanyaan dengan Y (Ya) atau N (Tidak).
...
=== HASIL DIAGNOSIS ===
Hasil menurut aturan ketat: Keracunan Staphylococcus aureus
Hasil menurut probabilitas: Berdasarkan bobot gejala, kemungkinan tertinggi adalah Keracunan Staphylococcus aureus (100.00%)
```

## Catatan

- Hasil aplikasi adalah **indikasi awal berbasis rule**, bukan pengganti diagnosis medis profesional.
- Jika gejala berat (misalnya pingsan, demam tinggi, atau kelumpuhan), segera konsultasi ke tenaga medis.
