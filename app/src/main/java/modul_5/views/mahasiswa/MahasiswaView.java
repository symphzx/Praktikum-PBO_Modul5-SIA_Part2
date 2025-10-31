package modul_5.views.mahasiswa;

import modul_5.controllers.MahasiswaController;
import modul_5.models.MatkulAmbil;
import modul_5.util.CLIUtil;

public class MahasiswaView {

    private MahasiswaController mahasiswaController;

    public MahasiswaView() {
        this.mahasiswaController = new MahasiswaController();
    }

    public void render() {
        int menuInput;
        do {
            menuInput = CLIUtil.getIntDialog("""
                    ==== Menu Mahasiswa ====
                    1. Hitung Nilai Akhir Mahasiswa
                    2. Hitung Rata-Rata Nilai Akhir Mahasiswa
                    3. Print Banyak Mahasiswa Yang Tidak Lulus Mata Kuliah
                    4. Print Semua Mata Kuliah Yang Diambil Mahasiswa
                    0. Kembali
                    Masukkan pilihan Anda:
                    """);
            switch (menuInput) {
                case 1:
                    handleHitungNilaiAkhir();
                    break;
                case 2:
                    handleHitungRataRataNR();
                    break;
                case 3:
                    handleMahasiswaTidakLulus();
                    break;
                case 4:
                    handleDaftarMataKuliah();
                    break;
                case 0:
                    CLIUtil.showMessageDialog("Kembali ke menu utama...");
                    break;
                default:
                    CLIUtil.showWarningDialog("Pilihan tidak valid, coba lagi!");
                    break;
            }
        } while (menuInput != 0);
    }

    private void handleHitungNilaiAkhir() {
        String nim = CLIUtil.getStringDialog("Masukkan NIM Mahasiswa:");
        if (nim.isEmpty()) {
            CLIUtil.showWarningDialog("NIM tidak boleh kosong!");
            return;
        }
        String isDoktor = CLIUtil.getStringDialog("Apakah Mahasiswa Doktor? (y/n): ");
        if (isDoktor.equalsIgnoreCase("y")) {
            if (this.mahasiswaController.getNA(nim) == 0) {
                CLIUtil.showWarningDialog("NIM tidak ditemukan!");
            }else{
                CLIUtil.showMessageDialog("=== Nilai Akhir ===\n" + this.mahasiswaController.getNA(nim));
            }
        } else {
            String kodeMK = CLIUtil.getStringDialog("Masukkan Kode Mata Kuliah:");
            if (kodeMK.isEmpty()) {
                CLIUtil.showWarningDialog("Kode Mata Kuliah tidak boleh kosong!");
                return;
            }
            if(this.mahasiswaController.getNA(nim, kodeMK) == 0) {
                CLIUtil.showWarningDialog("NIM atau Kode Mata Kuliah tidak ditemukan!");
            }else{
                CLIUtil.showMessageDialog("=== Nilai Akhir ===\n" + this.mahasiswaController.getNA(nim, kodeMK));
            }
        }
    }

    private void handleHitungRataRataNR() {
        String kodeMK = CLIUtil.getStringDialog("Masukkan Kode Mata Kuliah:");
        if (kodeMK.isEmpty()) {
            CLIUtil.showWarningDialog("Kode Mata Kuliah tidak boleh kosong!");
            return;
        }
        if(this.mahasiswaController.getNR(kodeMK) == 0) {
            CLIUtil.showWarningDialog("Kode Mata Kuliah tidak ditemukan!");
        }else{
            CLIUtil.showMessageDialog("=== Nilai Rata-Rata ===\n" + this.mahasiswaController.getNR(kodeMK));
        }
    }

    private void handleMahasiswaTidakLulus() {
        String kodeMK = CLIUtil.getStringDialog("Masukkan Kode Mata Kuliah:");
        if (kodeMK.isEmpty()) {
            CLIUtil.showWarningDialog("Kode Mata Kuliah tidak boleh kosong!");
            return;
        }
        if(this.mahasiswaController.getNALulus(kodeMK).equalsIgnoreCase("")) {
            CLIUtil.showWarningDialog("Kode Mata Kuliah tidak ditemukan!");
        }else{
            CLIUtil.showMessageDialog("=== Jumlah Mahasiswa Tidak Lulus ===\n" + this.mahasiswaController.getNALulus(kodeMK));
        }
    }

    private void handleDaftarMataKuliah() {
        String nim = CLIUtil.getStringDialog("Masukkan NIM Mahasiswa:");
        if (nim.isEmpty()) {
            CLIUtil.showWarningDialog("NIM tidak boleh kosong!");
            return;
        }
        if(this.mahasiswaController.getListMatkulAmbil(nim).isEmpty()) {
            CLIUtil.showWarningDialog("NIM tidak ditemukan!");
        }
        for (MatkulAmbil matkulAmbil : this.mahasiswaController.getListMatkulAmbil(nim)) {
            CLIUtil.showMessageDialog("=== Daftar Mata Kuliah Diambil ===\n" + matkulAmbil.toString());
        }
    }
}
