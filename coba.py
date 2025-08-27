# Inisialisasi variabel
total_nilai = 0
jumlah_nilai = 0
selesai = False

# Perulangan untuk input nilai
while not selesai:
    nilai = float(input("Masukkan nilai: "))
    total_nilai += nilai
    jumlah_nilai += 1
    
    jawaban = input("Apakah Anda ingin menambahkan nilai lain? (ya/tidak): ")
    if jawaban.lower() == "tidak":
        selesai = True

# Menghitung rata-rata
rata_rata = total_nilai / jumlah_nilai

# Seleksi kelulusan
if rata_rata >= 60:
    print("Anda Lulus")
else:
    print("Anda Tidak Lulus")
