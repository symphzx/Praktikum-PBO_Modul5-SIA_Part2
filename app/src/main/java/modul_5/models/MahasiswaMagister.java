package modul_5.models;

import java.util.ArrayList;
import java.util.List;

public class MahasiswaMagister extends Mahasiswa implements PenelitianPrintable {
    private List<MatkulAmbil> mataKuliahDiambil;
    private String judulTesis;

    public MahasiswaMagister(String judulTesis, String nim, String kodeJurusan, String nama, String tempatLahir, String tanggalLahir, String alamat, String telepon){
        super(nim, kodeJurusan, nama, tempatLahir, tanggalLahir, alamat, telepon);
        this.judulTesis = judulTesis;
        this.mataKuliahDiambil = new ArrayList<>();
    }
    
    public String getJudulTesis(){
        return this.judulTesis;
    }

    public void setJudulTesis(String judulTesis){
        this.judulTesis = judulTesis;
    }
    
    public List<MatkulAmbil> getMatkulDiambil(){
        return this.mataKuliahDiambil;
    }

    public void addMatkulDiambil(MatkulAmbil matkulAmbil){
        this.mataKuliahDiambil.add(matkulAmbil);
    }

    public void setMatkulDiambil(List<MatkulAmbil> mataKuliahDiambil){
        this.mataKuliahDiambil = mataKuliahDiambil;
    }

    @Override
    public String printJudulPenelitian(){
        return "Judul Penelitian Tesis: " + getJudulTesis();
    }

    @Override
    public String toString(){
        String listMk = "";
            for (MatkulAmbil mk : getMatkulDiambil()) {
                listMk += mk.toString() + "\n";
            }

        return  super.toString() + "\n" +
                "List Mata Kuliah Diambil: \n" + listMk +
                this.printJudulPenelitian() + "\n";
    }
    
}
