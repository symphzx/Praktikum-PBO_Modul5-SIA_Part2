package modul_5.models;

public class Mahasiswa extends User {
    private String nim;
    private String kodeJurusan;

    public Mahasiswa(String nim, String kodeJurusan, String nama, String tempatLahir, String tanggalLahir, String alamat, String telepon){
        super(nama, alamat, tempatLahir, tanggalLahir, telepon, UserType.MAHASISWA);
        this.nim = nim;
        this.kodeJurusan = kodeJurusan;
    }

    public String getNim(){
        return this.nim;
    }

    public void setNim(String nim){
        this.nim = nim;
    }

    public String getKodeJurusan(){
        return this.kodeJurusan;
    }

    public void setKodeJurusan(String kodeJurusan){
        this.kodeJurusan = kodeJurusan;
    }

    @Override
    public String toString(){
        return  "NIM: " + this.getNim() + "\n" +
                "Kode Jurusan: " + this.getKodeJurusan() + "\n" +
                "Nama: " + this.getNama() + "\n" +
                "Tempat, Tanggal Lahir: " + this.getTempatTanggalLahir() + "\n" +
                "Alamat: " + this.getAlamat() + "\n" +
                "Telepon: " + this.getTelepon() + "\n" +
                "User Type: " + this.getType();
    }
}
