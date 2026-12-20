public class Dosen {

    String nidn;
    String nama;
    String bidangKeahlian;

    void setData(String nidn, String nama, String bidangKeahlian) {
        this.nidn = nidn;
        this.nama = nama;
        this.bidangKeahlian = bidangKeahlian;
    }

    void cetakInfoDosen() {
        System.out.println("NIDN            : " + this.nidn);
        System.out.println("Nama Dosen      : " + this.nama);
        System.out.println("Bidang Keahlian : " + this.bidangKeahlian);
    }

    public static void main(String[] args) {
        Dosen dosen1 = new Dosen();
        dosen1.setData("08993101422", "Setya Gantenk", "HACKER HANDAL");
        dosen1.cetakInfoDosen();
    }
}