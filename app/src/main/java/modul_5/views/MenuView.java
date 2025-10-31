package modul_5.views;

import modul_5.util.CLIUtil;
import modul_5.views.dosen.DosenView;
import modul_5.views.mahasiswa.MahasiswaView;
import modul_5.views.staff.StaffView;
import modul_5.views.user.UserView;

public class MenuView {
    private MahasiswaView mahasiswaView;
    private DosenView dosenView;
    private UserView userView;
    private StaffView staffView;

    public MenuView() {
        this.mahasiswaView = new MahasiswaView();
        this.userView = new UserView();
        this.dosenView = new DosenView();
        this.staffView = new StaffView();
    }

    public void render() { 
        int pilihan;
        do {
            pilihan = CLIUtil.getIntDialog("""
                ==== Menu SIA ====
                1. Menu User
                2. Menu Mahasiswa
                3. Menu Dosen
                4. Menu Staff
                0. Exit
                Masukkan pilihan Anda:
                """);
                switch (pilihan) {
                    case 1 : 
                        userView.render();
                        break;
                    case 2 : 
                        mahasiswaView.render();
                        break;
                    case 3 : 
                        dosenView.render();
                        break;
                    case 4 : 
                        staffView.render();
                        break;
                    case 0 : 
                        CLIUtil.showMessageDialog("Program ditutup. Terima kasih!");
                        break;
                    default : 
                        CLIUtil.showWarningDialog("Pilihan tidak valid, coba lagi!");
                        break;
                    }
                } while (pilihan != 0);
        // printMenu();
        // handleMenuInput();
    }

    // private void printMenu() {
    //     System.out.println("Menu SIA: ");
    //     System.out.println("1. Menu User");
    //     System.out.println("2. Menu Mahasiswa");
    //     System.out.println("3. Menu Dosen");
    //     System.out.println("4. Menu Staff");
    //     System.out.println("0. Exit");
    // }

    // private void handleMenuInput() {
    //     int menuInput = CLIUtil.getInt();
    //     while (menuInput != 0) {
    //         switch (menuInput) {
    //             case 1:
    //                 this.userView.render();
    //                 break;
    //             case 2:
    //                 this.mahasiswaView.render();
    //                 break;
    //             case 3:
    //                 this.dosenView.render();
    //                 break;
    //             case 4:
    //                 this.staffView.render();
    //                 break;
    //             default:
    //                 break;
    //         }
    //         printMenu();
    //         menuInput = CLIUtil.getInt();
    //     }
    // }
}
