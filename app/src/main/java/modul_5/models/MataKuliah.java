package modul_5.models;

public class MataKuliah {
    private String kodeMK;
    private int sksMK;
    private String namaMK;

    public MataKuliah(String kodeMK, int sksMK, String namaMK){
        this.kodeMK = kodeMK;
        this.sksMK = sksMK;
        this.namaMK = namaMK;
    }

    public String getKode(){
        return this.kodeMK;
    }

    public void setKode(String kodeMK){
        this.kodeMK = kodeMK;
    }

    public int getSks(){
        return this.sksMK;
    }

    public void setSks(int sksMK){
        this.sksMK = sksMK;
    }

    public String getNama(){
        return this.namaMK;
    }

    public void setNama(String namaMK){
        this.namaMK = namaMK;
    }

    public String toString(){
        return "Kode Mata Kuliah: " + this.getKode() + "\n" +
                "SKS Mata Kuliah: " + this.getSks() + "\n" +
                "Nama Mata Kuliah: " + this.getNama() + "\n";
    }
}
