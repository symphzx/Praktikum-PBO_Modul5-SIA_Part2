package modul_5.models;

public class DosenHonorer extends Dosen {
    private double honorPerSKS;

    public DosenHonorer(double honorPerSKS, String departemen, String nik, String nama, String alamat, String tempatLahir, String tanggalLahir, String telepon){
        super(departemen, nik, nama, alamat, tempatLahir, tanggalLahir, telepon, UserType.DOSEN_HONORER);
        this.honorPerSKS = honorPerSKS;
    }

    public double getHonorPerSKS(){
        return this.honorPerSKS;
    }

    public void setHonorPerSKS(double honorPerSKS){
        this.honorPerSKS = honorPerSKS;
    }

    @Override
    public String toString(){
        return
                super.toString() +
                "Honor per SKS: " + this.getHonorPerSKS();
    }
}
