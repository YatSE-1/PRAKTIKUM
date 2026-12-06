public class Lion {
    public String nama;
    public String warnaBulu;
    public int usia;

    public double bb;
    public boolean statusJinak;
    public String majikan;

    public void cetakInformasi() {
        System.out.println("Nama Singa      : " + nama);
        System.out.println("Warna Bulu      : " + warnaBulu);
        System.out.println("Usia            : " + usia + " tahun");
        System.out.println("Berat Badan     : " + bb + " kg");
        System.out.println("Status Jinak    : " + statusJinak);
        System.out.println("Majikan         : " + majikan);
    }

    public boolean apakahJinak() {
        return statusJinak;
    }
}