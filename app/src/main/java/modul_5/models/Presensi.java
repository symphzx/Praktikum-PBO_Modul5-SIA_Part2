package modul_5.models;

public class Presensi {
    private String tanggal;
    private int status;

    public Presensi(String tanggal, int status){
        this.tanggal = tanggal;
        this.status = status;
    }

    public String getTanggal(){
        return this.tanggal;
    }

    public void setTanggal(String tanggal){
        this.tanggal = tanggal;
    }

    public int getStatus(){
        return this.status;
    }

    public void setStatus(int status){
        this.status = status;
    }

    public String toString(){
        return this.getTanggal() + ", " + this.getStatus();
    }
}
