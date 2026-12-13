public class Tugas1_2 {
    public static void main(String[] args) {

        int[] anArray = new int[11];

        for (int i = 0; i < anArray.length; i++) {
            double N = Math.pow(2, i);
            anArray[i] = (int) N;
        }

        for (int i = 0; i < anArray.length; i++) {
            System.out.println("anArray[" + i + "] = " + anArray[i]);
        }
    }
}