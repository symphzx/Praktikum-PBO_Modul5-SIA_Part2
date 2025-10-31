package modul_5.controllers;

import java.util.List;

import modul_5.models.Mahasiswa;
import modul_5.models.MatkulAmbil;
import modul_5.repository.MahasiswaRepository;

public class MahasiswaController {
    private MahasiswaRepository mahasiswaRepository;

    public MahasiswaController() {
        this.mahasiswaRepository = new MahasiswaRepository();
    }

    public void updateMahasiswa(){

    }

    public Mahasiswa[] getAllMahasiswa(){
        return new Mahasiswa[0];
    }

    public Mahasiswa getMahasiswaByNim(String nim){
        return null;
    }

    public double getNA(String nim, String kodeMK){
        return mahasiswaRepository.hitungNA(nim, kodeMK);
    }

    public double getNA(String nim){
        return mahasiswaRepository.hitungNA(nim);
    }

    public double getNR(String kodeMK){
        return mahasiswaRepository.hitungNR(kodeMK);
    }

    public String getNALulus(String kodeMK){
        return mahasiswaRepository.hitungNA(kodeMK, true);
    }

    public List<MatkulAmbil> getListMatkulAmbil(String nim){
        return mahasiswaRepository.findMatkulAmbil(nim);
    }
}
