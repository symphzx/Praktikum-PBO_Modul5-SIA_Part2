package modul_5.views.staff;

import modul_5.controllers.StaffController;
import modul_5.util.CLIUtil;

public class StaffView {
    private StaffController staffController;

    public StaffView() {
        this.staffController = new StaffController();
    }
    public void render() {
        int menuInput;
        do {
            menuInput = CLIUtil.getIntDialog("""
                    ==== Menu Staff ====
                    1. Hitung Gaji Staff
                    0. Kembali
                    Masukkan pilihan Anda:
                    """);
            switch (menuInput) {
                case 1:
                    handleHitungGaji();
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

    private void handleHitungGaji() {
        String nik = CLIUtil.getStringDialog("Masukkan NIK Staff:");
        if (nik.isEmpty()) {
            CLIUtil.showWarningDialog("NIK tidak boleh kosong!");
            return;
        }
        if (this.staffController.getGaji(nik) == 0) {
            CLIUtil.showWarningDialog("NIK tidak ditemukan!");
        }else{
            CLIUtil.showMessageDialog("=== Gaji Staff NIK " + nik + " ===\n" + this.staffController.getGaji(nik));
        }
    }
}
