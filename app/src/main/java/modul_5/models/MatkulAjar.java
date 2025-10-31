package modul_5.models;

import java.util.ArrayList;
import java.util.List;

public class MatkulAjar {
    private MataKuliah matkul;
    private List<PresensiStaff> listPresensiStaff;

    public MatkulAjar(MataKuliah matkul){
        this.matkul = matkul;
        this.listPresensiStaff = new ArrayList<>();
    }
    
    public MataKuliah getMatkul(){
        return this.matkul;
    }

    public void setMatkul(MataKuliah matkul){
        this.matkul = matkul;
    }

    public List<PresensiStaff> getListPresensiStaff(){
        return this.listPresensiStaff;
    }

    public void setListPresensiStaff(List<PresensiStaff> listPresensiStaff){
        this.listPresensiStaff = listPresensiStaff;
    }

    public void addListPresensiStaff(PresensiStaff listPresensiStaff){
        this.listPresensiStaff.add(listPresensiStaff);
    }

    public String toString(){
        String presensi = "";
        for(PresensiStaff p : getListPresensiStaff()){
            presensi += p.toString() + "\n";
        }
        return
                this.getMatkul().toString() +
                "Presensi: " + presensi;
    }
    
}
