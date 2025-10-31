package modul_5.controllers;

import modul_5.repository.StaffRepository;

public class StaffController {
    private StaffRepository staffRepository;

    public StaffController(){
        this.staffRepository = new StaffRepository();
    }

    public double getGaji(String nik){
        return this.staffRepository.hitungGajiStaff(nik);
    }
}
