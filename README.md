# Aplikasi Kantin Kampus

Aplikasi sederhana untuk menampilkan daftar menu dan detail menu kantin kampus.

## Layar yang Dibuat

1. **Layar Daftar Menu (Kondisi Loading)**
   - Menampilkan judul layar **Daftar Menu**, tombol **Muat Ulang**, dan `CircularProgressIndicator` yang berputar di tengah layar saat data sedang dimuat (±1 detik).

   ![Layar Loading](docs/1-loading.png)

2. **Layar Daftar Menu (Setelah Data Dimuat)**
   - Menampilkan judul layar **Daftar Menu**, tombol **Muat Ulang**, serta daftar menu (nama tebal dan harga terformat rupiah) yang dipisahkan oleh `HorizontalDivider`.

   ![Layar Daftar Menu](docs/2-daftar.png)

3. **Layar Detail Menu**
   - Menampilkan tombol kembali `←` (ukuran besar), nama menu, harga rupiah, kategori, dan deskripsi menu yang dipilih.

   ![Layar Detail Menu](docs/3-detail.png)

---

## Pembagian Berkas (Architecture Breakdown)

- **UI (User Interface)**: `MenuListScreen.kt` dan `MenuDetailScreen.kt`
- **ViewModel**: `MenuViewModel.kt`
- **Repository**: `MenuRepository.kt`
