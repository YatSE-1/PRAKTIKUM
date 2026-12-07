package Horse;

public class TestHorse {
    public static void main(String[] args) {
        Horse kuda = new Horse();

        kuda.name = "Thunder";
        kuda.color = "Cokelat";
        kuda.age = 4;
        kuda.weight = 350.5;

        kuda.adopt("Andi");

        kuda.printInformation();

        System.out.println("Apakah jinak? " + kuda.isTamed());

        kuda.release();

        System.out.println("Apakah jinak? " + kuda.isTamed());
    }
}