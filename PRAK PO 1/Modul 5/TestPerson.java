package OOP;

public class TestPerson {
    public static void main(String[] args) {

        Person dokter = new Person();
      
        dokter.name = "Andi";
        dokter.gender = 'L';
        dokter.age = 30;
        dokter.dateOfBirth = "15-08-1996";
        dokter.height = 175.5f;
        dokter.weight = 68.5f;
        dokter.address = "Bandung";
        
        dokter.cetakBiodata(
                dokter.name,
                dokter.gender,
                dokter.address);

        System.out.println();
        
        dokter.cetakFisik(
                dokter.age,
                dokter.dateOfBirth,
                dokter.height,
                dokter.weight);
    }
}