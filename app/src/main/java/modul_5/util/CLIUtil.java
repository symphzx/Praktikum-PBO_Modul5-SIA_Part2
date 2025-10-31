package modul_5.util;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class CLIUtil {
    private static Scanner scanner;

    static {
        scanner = new Scanner(System.in);
    }

    public static int getInt() {
        return scanner.nextInt();
    }

    public static String getString() {
        return scanner.nextLine();
    }

    public static int getIntDialog(String message) {
        while (true) {
            String input = JOptionPane.showInputDialog(null, message, "Input Angka", JOptionPane.QUESTION_MESSAGE);
            if (input == null) {
                // Jika user menekan Cancel → return -1 agar bisa ditangani di luar
                return -1;
            }
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Masukkan angka yang valid!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static String getStringDialog(String message) {
        String input = JOptionPane.showInputDialog(null, message, "Input Teks", JOptionPane.QUESTION_MESSAGE);
        return (input != null) ? input.trim() : "";
    }

    public static void showMessageDialog(String message) {
        JOptionPane.showMessageDialog(null, message, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void showWarningDialog(String message) {
        JOptionPane.showMessageDialog(null, message, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }
}
