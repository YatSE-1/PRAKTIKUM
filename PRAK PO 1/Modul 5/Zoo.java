import Horse.Horse;
import Kangaroo.Kangaroo;
// import Kucing.Kucing;  // sesuaikan package Kucing Anda

public class Zoo {
    public static void main(String[] args) {

        Kucing michael = new Kucing();
        michael.nama = "Michael";
        michael.warnaBulu = "Hitam";
        michael.usia = 2;
        michael.bb = 3.5;
        michael.diadops("Setya");
        michael.cetakInformatsi();

        System.out.println();

        Kangaroo joey = new Kangaroo();
        joey.name = "Joey";
        joey.color = "Coklat";
        joey.age = 3;
        joey.weight = 35.0;
        joey.adopt("Budi");
        joey.printInformation();

        System.out.println();

        Horse spirit = new Horse();
        spirit.name = "Spirit";
        spirit.color = "Putih";
        spirit.age = 5;
        spirit.weight = 400.0;
        spirit.adopt("Andi");
        spirit.printInformation();
    }
}