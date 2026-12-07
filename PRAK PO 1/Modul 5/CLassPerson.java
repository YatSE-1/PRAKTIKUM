package OOP;
import java.lang.*;
public class CLassPerson {
    public String name;
    public char gender;
    public int age;
    public String dateOfBirth;
    public float height;
    public float weight;
    public String address;
    public void cetakBiodata() {
        System.out.println("Nama : " + name);
        System.out.println("Jenis Kelamin : " + gender);
        System.out.println("Umur : " + age);
        System.out.println("Tanggal Lahir : " + dateOfBirth);
        System.out.println("Tinggi Badan : " + height);
        System.out.println("Berat Badan : " + weight);
        System.out.println("Alamat : " + address);
    }
}
