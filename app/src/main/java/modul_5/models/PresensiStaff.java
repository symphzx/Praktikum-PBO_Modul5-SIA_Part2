package modul_5.models;

public class PresensiStaff extends Presensi {
    private int jam;
    
    public PresensiStaff(int jam, String tanggal, int status){
        super(tanggal, status);
        this.jam = jam;
    }

    public int getJam(){
        return this.jam;
    }

    public void setJam(int jam){
        this.jam = jam;
    }
    
    public String toString(){
        return this.getJam() + " Jam / " + this.getTanggal() + ", " + this.getStatus();
    }
}
