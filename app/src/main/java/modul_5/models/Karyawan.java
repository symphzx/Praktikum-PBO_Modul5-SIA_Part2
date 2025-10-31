package modul_5.models;

import java.util.ArrayList;
import java.util.List;

public class Karyawan extends Staff{
    private double salary;
    private List<PresensiStaff> listPresensiStaff;

    public Karyawan(double salary, String nik, String nama, String alamat, String tempatLahir, String tanggalLahir, String telepon){
        super(nik, nama, alamat, tempatLahir, tanggalLahir, telepon, UserType.KARYAWAN);
        this.salary = salary;
        this.listPresensiStaff = new ArrayList<>();
    }

    public double getSalary(){
        return this.salary;
    }

    public void setSalary(double salary){
        this.salary = salary;
    }

    public List<PresensiStaff> getPresensiStaff(){
        return this.listPresensiStaff;
    }

    public void setPresensiStaff(List<PresensiStaff> listPresensiStaff){
        this.listPresensiStaff = listPresensiStaff;
    }

    public void addPresensiStaff(PresensiStaff presensiStaff){
        this.listPresensiStaff.add(presensiStaff);
    }

    @Override
    public String toString(){
        String presensi = "";
        for(PresensiStaff p : getPresensiStaff()){
            presensi += p.toString() + "\n";
        }
        return  super.toString() + "\n" +
                "Presensi: " + presensi;
    }
}
