package modul_5.models;

import java.util.ArrayList;
import java.util.List;

public class MahasiswaSarjana extends Mahasiswa {
    private List<MatkulAmbil> mataKuliahDiambil;

    public MahasiswaSarjana(String nim, String kodeJurusan, String nama, String tempatLahir, String tanggalLahir, String alamat, String telepon){
        super(nim, kodeJurusan, nama, tempatLahir, tanggalLahir, alamat, telepon);
        this.mataKuliahDiambil = new ArrayList<>();
    }
    
    public List<MatkulAmbil> getMatkulDiambil(){
        return this.mataKuliahDiambil;
    }
    
    public void setMatkulDiAmbil(List<MatkulAmbil> mataKuliahDiambil){
        this.mataKuliahDiambil = mataKuliahDiambil;
    }

    public void addMatkulDiambil(MatkulAmbil matkulAmbil){
        this.mataKuliahDiambil.add(matkulAmbil);
    }

    
    @Override
    public String toString(){
        String listMk = "";
            for (MatkulAmbil mk : getMatkulDiambil()) {
                listMk += mk.toString() + "\n";
            }

        return  super.toString() + "\n" +
                "List Mata Kuliah Diambil: \n" + listMk;
    }
}
