public class PersegiPanjang {

    double panjang;
    double lebar;

    void setDimensi(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    double hitungLuas() {
        return this.panjang * this.lebar;
    }

    double hitungKeliling() {
        return 2 * (this.panjang + this.lebar);
    }

    public static void main(String[] args) {

        PersegiPanjang persegi1 = new PersegiPanjang();

        persegi1.setDimensi(10, 5);

        System.out.println("Panjang  : " + persegi1.panjang);
        System.out.println("Lebar    : " + persegi1.lebar);
        System.out.println("Luas     : " + persegi1.hitungLuas());
        System.out.println("Keliling : " + persegi1.hitungKeliling());
    }
}