package Kangaroo;

public class Main {
    public static void main(String[] args) {

        Kangaroo kanguru = new Kangaroo();

        kanguru.name = "Jack";
        kanguru.color = "Cokelat";
        kanguru.age = 4;
        kanguru.weight = 35.5;

        kanguru.adopt("Budi");

        System.out.println();
        kanguru.printInformation();

        System.out.println("\nApakah jinak? " + kanguru.isTamed());

        kanguru.release();

        System.out.println("Apakah jinak? " + kanguru.isTamed());
    }
}