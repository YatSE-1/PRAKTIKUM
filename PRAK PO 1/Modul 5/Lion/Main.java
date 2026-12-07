public class Main {
    public static void main(String[] args) {
        Lion singa = new Lion();

        singa.nama = "Simba";
        singa.warnaBulu = "Coklat Keemasan";
        singa.usia = 5;
        singa.bb = 180.5;
        singa.statusJinak = true;
        singa.majikan = "Pak Budi";

        singa.cetakInformasi();

        System.out.println("Apakah jinak? " + singa.apakahJinak());
    }
}