package modul_5.models;

public class Staff extends User {
    private String nik;

    public Staff(String nik, String nama, String alamat, String tempatLahir, String tanggalLahir, String telepon, UserType type) {
        super(nama, alamat, tempatLahir, tanggalLahir, telepon, type);
        this.nik = nik;
    }

    public String getNik() {
        return nik;
    }

    public void setNik(String nik){
        this.nik = nik;
    }

    
    @Override
    public String toString(){
        return "NIK: " + this.getNik() + "\n" +
               "Nama: " + this.getNama() + "\n" +
                "Tempat, Tanggal Lahir: " + this.getTempatTanggalLahir() + "\n" +
                "Alamat: " + this.getAlamat() + "\n" +
                "Telepon: " + this.getTelepon() + "\n" +
                "User Type: " + this.getType();
    }
}
