import java.awt.Color;
public class LingkunganRumah {
    public static void main(String [] args) {
        Kucing michael = new Kucing();
        Kucing garfield = new Kucing();
        michael.warnaBulu = new Color (0, 1, 1);
        michael.nama = "Michael";
        michael.usia = 2;
        michael.bb = 3.5;
        michael.diadopsi("Setya");
        michael.cetakInformasi();
        //some Code
    }
}
