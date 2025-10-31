package modul_5.models;

import java.util.ArrayList;
import java.util.List;

public class MatkulAmbil {
    private MataKuliah matkul;
    private List<Presensi> listPresensi;
    private int nilai;
    private int nilai2;
    private int nilai3;

    public MatkulAmbil(MataKuliah matkul){
        this.matkul = matkul;
        this.listPresensi = new ArrayList<>();
    }

    public MataKuliah getMatkul(){
        return this.matkul;
    }

    public void setMatkul(MataKuliah matkul){
        this.matkul = matkul;
    }
    
    public List<Presensi> getListPresensi(){
        return this.listPresensi;
    }

    public void setListPresensi(List<Presensi> listPresensi){
        this.listPresensi = listPresensi;
    }

    public void addListPresensi(Presensi listPresensi){
        this.listPresensi.add(listPresensi);
    }

    public int getNilai(){
        return this.nilai;
    }

    public int getNilai2(){
        return this.nilai2;
    }

    public int getNilai3(){
        return this.nilai3;
    }

    public void setNilai(int nilai){
        this.nilai = nilai;
    }

    public void setNilai2(int nilai){
        this.nilai2 = nilai;
    }
    public void setNilai3(int nilai){
        this.nilai3 = nilai;
    }

    public String toString(){
        String presensi = "";
        for(Presensi p : getListPresensi()){
            presensi += p.toString() + "\n";
        }

        return
            this.getMatkul().toString() +
            "Presensi: " + presensi +
            "Nilai: " + this.getNilai() + ", " + this.getNilai2() + ", " + this.getNilai3();
    }
    
}
