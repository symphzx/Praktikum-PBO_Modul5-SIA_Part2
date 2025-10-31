package modul_5.models;

public abstract class User {
    private String nama;
    private String alamat;
    private String tempatLahir;
    private String tanggalLahir;
    private String telepon;
    private UserType type;

    public User(String nama, String alamat, String tempatLahir, String tanggalLahir, String telepon, UserType type) {
        this.nama = nama;
        this.alamat = alamat;
        this.tempatLahir = tempatLahir;
        this.tanggalLahir = tanggalLahir;
        this.telepon = telepon;
        this.type = type;
    }

    public abstract String toString();

    public String getTempatTanggalLahir(){
        return tempatLahir + ", " + tanggalLahir;
    }

    public String getNama() {
        return this.nama;
    }

    public void setNama(String nama){
        this.nama = nama;
    }

    public String getAlamat() {
        return this.alamat;
    }

    public void setAlamat(String alamat){
        this.alamat = alamat;
    }

    public String getTempatLahir() {
        return this.tempatLahir;
    }

    public void setTematLahir(String tempatLahir){
        this.tempatLahir = tempatLahir;
    }

    public String getTanggalLahir() {
        return this.tanggalLahir;
    }

    public void setTanggalLahir(String tanggalLahir){
        this.tanggalLahir = tanggalLahir;
    }

    public String getTelepon(){
        return this.telepon;
    }

    public void setTelepon(String telepon){
        this.telepon = telepon;
    }

    public UserType getType() {
        return this.type;
    }

    public void setType(UserType type){
        this.type = type;
    }
}
