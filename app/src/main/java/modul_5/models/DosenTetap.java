package modul_5.models;

public class DosenTetap extends Dosen {
    private double salary;

    public DosenTetap(double salary, String departemen, String nik, String nama, String alamat, String tempatLahir, String tanggalLahir, String telepon){
        super(departemen, nik, nama, alamat, tempatLahir, tanggalLahir, telepon, UserType.DOSEN_TETAP);
        this.salary = salary;
    }

    public double getSalary(){
        return this.salary;
    }

    public void setSalary(double salary){
        this.salary = salary;
    }

    @Override
    public String toString(){
        return
                super.toString() +
                "Salary: " + this.getSalary();
        }
} 
