package modul_5.controllers;

import modul_5.repository.DosenRepository;

public class DosenController {
    private DosenRepository dosenRepository;

    public DosenController() {
        this.dosenRepository = new DosenRepository();
    }

    public String getListJamMatkulDiajar(String nik) {
        return this.dosenRepository.getJamMatkulAjar(nik);
    }
}
