public class ArrayMulti {
    public static void main (String [] args ) {
        //Elemen 512 x 128 dari integer array
        int[][] twoD = new int[512] [128];
        //karakter array 8 x 16 x 24
        char[][][] threeD = new char[8][16][24];
        //string array 4 baris x 2 kolom
        String[][] kiddos = {{"Albara", "Aldebaran" },
                    {"Arham", "Adit" },
                    {"Koko", "Zyo"},
                    {"Kalista", "Zaki"}
                };
                System.out.println(kiddos[0][0]);
    }
}
