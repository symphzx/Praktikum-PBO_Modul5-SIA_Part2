package modul_5.views.dosen;

import modul_5.controllers.DosenController;
import modul_5.util.CLIUtil;

public class DosenView {
    private DosenController dosenController;

    public DosenView() {
        this.dosenController = new DosenController();
    }

    public void render() {
        int menuInput;
        do {
            menuInput = CLIUtil.getIntDialog("""
                    ==== Menu Dosen ====
                    1. Hitung Jam Mengajar Dosen
                    0. Kembali
                    Masukkan pilihan Anda:
                    """);
            switch (menuInput) {
                case 1:
                    handleJamMengajar();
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

    private void handleJamMengajar() {
        String nik = CLIUtil.getStringDialog("Masukkan NIK Dosen:");
        if (nik.isEmpty()) {
            CLIUtil.showWarningDialog("NIK tidak boleh kosong!");
            return;
        }
        if (this.dosenController.getListJamMatkulDiajar(nik).isEmpty()) {
            CLIUtil.showWarningDialog("NIK tidak ditemukan!");
        }else{
            CLIUtil.showMessageDialog("=== Daftar Jam Mengajar ===\n" + this.dosenController.getListJamMatkulDiajar(nik));
        }
    }
}
