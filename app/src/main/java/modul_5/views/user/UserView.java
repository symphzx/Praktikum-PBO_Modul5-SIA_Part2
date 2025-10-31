package modul_5.views.user;

import modul_5.controllers.UserController;
import modul_5.models.User;
import modul_5.util.CLIUtil;

public class UserView {

    UserController userController;

    public UserView() {
        this.userController = new UserController();
    }

    public void render() {
        int menuInput;
        do {
            menuInput = CLIUtil.getIntDialog("""
                    ==== Menu User ====
                    1. Print Data User
                    0. Kembali
                    Masukkan pilihan Anda:
                    """);
            switch (menuInput) {
                case 1:
                    handlePrintUser();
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

    private void handlePrintUser() {
        String name = CLIUtil.getStringDialog("Masukkan Nama User:");
        if (name.isEmpty()) {
            CLIUtil.showWarningDialog("Nama tidak boleh kosong!");
            return;
        }

        if (userController.getAllUsers(name).isEmpty()) {
            CLIUtil.showWarningDialog("Nama User tidak ditemukan!");
        }else{
            for (User user : userController.getAllUsers(name)) {
                CLIUtil.showMessageDialog("=== Daftar User ===\n" + user.toString());
            }
        }
    }
}
