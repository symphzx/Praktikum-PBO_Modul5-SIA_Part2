package modul_5.models;

import java.util.ArrayList;
import java.util.List;

public class Dosen extends Staff {
    private String departemen;
    private List<MatkulAjar> listMataKuliahDiajar;
    
    public Dosen(String departemen, String nik, String nama, String alamat, String tempatLahir, String tanggalLahir, String telepon, UserType type){
        super(nik, nama, alamat, tempatLahir, tanggalLahir, telepon, type);
        this.departemen = departemen;
        this.listMataKuliahDiajar = new ArrayList<>();
    }

    public String getDepartemen(){
        return this.departemen;
    }

    public void setDepartemen(String departemen){
        this.departemen = departemen;
    }

    public List<MatkulAjar> getMatkulDiajar(){
        return this.listMataKuliahDiajar;
    }

    public void setMatkul(List<MatkulAjar> listMataKuliahDiajar){
        this.listMataKuliahDiajar = listMataKuliahDiajar;
    }

    public void addMatkulDiajar(MatkulAjar matkulAjar){
        this.listMataKuliahDiajar.add(matkulAjar);
    }

    @Override
    public String toString(){
            String listMk = "";
            for (MatkulAjar mk : getMatkulDiajar()) {
                listMk += mk.toString() + "\n";
            }
        return
                super.toString() + "\n" +
                "Departemen: " + this.getDepartemen() + "\n" +
                "List Mata Kuliah Diajar: " + listMk + "\n";
    }
}
