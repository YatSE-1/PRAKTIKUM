public class Tugas2_1 {
    public static void main(String[] args) {

        int[] kumpulanNilai = {78, 85, 92, 64, 88, 95, 70};

        int nilaiTertinggi = kumpulanNilai[0];
        int nilaiTerendah = kumpulanNilai[0];

        for (int i = 1; i < kumpulanNilai.length; i++) {

            if (kumpulanNilai[i] > nilaiTertinggi) {
                nilaiTertinggi = kumpulanNilai[i];
            }

            if (kumpulanNilai[i] < nilaiTerendah) {
                nilaiTerendah = kumpulanNilai[i];
            }
        }

        System.out.println("Data dalam Array:");
        for (int nilai : kumpulanNilai) {
            System.out.print(nilai + " ");
        }

        System.out.println("\n\nNilai Tertinggi : " + nilaiTertinggi);
        System.out.println("Nilai Terendah  : " + nilaiTerendah);
    }
}