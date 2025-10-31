package modul_5.models;

public class MahasiswaDoktor extends Mahasiswa implements PenelitianPrintable {
    private String judulDisertasi;
    private int nilaiSidang;
    private int nilaiSidang2;
    private int nilaiSidang3;

    public MahasiswaDoktor(String judulDisertasi, String nim, String kodeJurusan, String nama, String tempatLahir, String tanggalLahir, String alamat, String telepon){
        super(nim, kodeJurusan, nama, tempatLahir, tanggalLahir, alamat, telepon);
        this.judulDisertasi = judulDisertasi;
    }

    public String getJudulDisertasi(){
        return this.judulDisertasi;
    }

    public void setJudulDisertasi(String judulDisertasi){
        this.judulDisertasi = judulDisertasi;
    }
    
    public int getNilai(){
        return this.nilaiSidang;
    }

    public int getNilai2(){
        return this.nilaiSidang2;
    }

    public int getNilai3(){
        return this.nilaiSidang3;
    }

    public void setNilai(int nilaiSidang){
        this.nilaiSidang = nilaiSidang;
    }

    public void setNilai2(int nilaiSidang){
        this.nilaiSidang2 = nilaiSidang;
    }

    public void setNilai3(int nilaiSidang){
        this.nilaiSidang3 = nilaiSidang;
    }

    @Override
    public String printJudulPenelitian(){
        return "Judul Penelitian Disertasi: " + getJudulDisertasi();
    }

    @Override
    public String toString(){
        return super.toString() + "\n" +
                this.printJudulPenelitian() + "\n" +
                "Nilai: " + this.getNilai() + ", " + this.getNilai2() + ", " + this.getNilai3() + "\n";
    }
}
