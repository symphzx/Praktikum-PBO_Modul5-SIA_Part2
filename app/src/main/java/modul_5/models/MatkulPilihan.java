package modul_5.models;

public class MatkulPilihan extends MataKuliah {
    private int jumlahMinimumMahasiswa;

    public MatkulPilihan(int jumlahMinimumMahasiswa, String kode, int sks, String nama){
        super(kode, sks, nama);
        this.jumlahMinimumMahasiswa = jumlahMinimumMahasiswa;
    }

    public int getPrasyarat(){
        return this.jumlahMinimumMahasiswa;
    }

    public void setPrasyarat(int jumlahMinimumMahasiswa){
        this.jumlahMinimumMahasiswa = jumlahMinimumMahasiswa;
    }

    @Override
    public String toString(){
        return
                "Kode Mata Kuliah: " + this.getKode() + "\n" +
                "SKS Mata Kuliah: " + this.getSks() + "\n" +
                "Nama Mata Kuliah: " + this.getNama() + "\n" +
                "Jumlah Minimum Mahasiswa: " + this.getPrasyarat() + "\n";
    }
    
}
