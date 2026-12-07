public class DasarArray {
    public static void main (String [] args) {
        int[] KumpulanNilai = {78, 85, 92, 64, 95, 70};
        System.out.println("Panjang Total Array:" + KumpulanNilai.length);
        System.out.println("\n--- PENELUSURAN DENGAN LOOP INDEKS TRADISIONAL ---");
        for (int i = 0; i < KumpulanNilai.length; i++ ) {
            System.out.println("Elemen Indeks ke [" + i + "] = " + KumpulanNilai[i]);
        }

        System.out.println ("\n PENELUSURAN DENGAN ENHANCED FOR-EACH---");
        int total = 0;
        for (int nilai : KumpulanNilai) {
            System.out.print(nilai + " ");
            total += nilai;
        }

        double rataRata = (double) total / KumpulanNilai.length;
        System.out.println("\nTotal Nilai : " + total + " | Rata-rata: " + rataRata);
    }    
}
