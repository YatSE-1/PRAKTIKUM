class Lion {
    private String name;
    private String color;
    private int age;
    private double weight;
    private boolean isTamed;
    private String owner;

    // Accessor (Getter)
    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getAge() {
        return age;
    }

    public double getWeight() {
        return weight;
    }

    public boolean getIsTamed() {
        return isTamed;
    }

    public String getOwner() {
        return owner;
    }

    // Mutator (Setter)
    public void setName(String name) {
        this.name = name;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setIsTamed(boolean isTamed) {
        this.isTamed = isTamed;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void printInformation() {
        System.out.println("Name     : " + getName());
        System.out.println("Color    : " + getColor());
        System.out.println("Age      : " + getAge());
        System.out.println("Weight   : " + getWeight());
        System.out.println("Is Tamed : " + getIsTamed());
        System.out.println("Owner    : " + getOwner());
    }
}

class Horse {
    private String name;
    private String color;
    private int age;
    private double weight;
    private boolean isTamed;
    private String owner;

    // Accessor (Getter)
    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getAge() {
        return age;
    }

    public double getWeight() {
        return weight;
    }

    public boolean getIsTamed() {
        return isTamed;
    }

    public String getOwner() {
        return owner;
    }

    // Mutator (Setter)
    public void setName(String name) {
        this.name = name;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setIsTamed(boolean isTamed) {
        this.isTamed = isTamed;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void printInformation() {
        System.out.println("Name     : " + getName());
        System.out.println("Color    : " + getColor());
        System.out.println("Age      : " + getAge());
        System.out.println("Weight   : " + getWeight());
        System.out.println("Is Tamed : " + getIsTamed());
        System.out.println("Owner    : " + getOwner());
    }
}

class Kangaroo {
    private String name;
    private String color;
    private int age;
    private double weight;
    private boolean isTamed;
    private String owner;

    // Accessor (Getter)
    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getAge() {
        return age;
    }

    public double getWeight() {
        return weight;
    }

    public boolean getIsTamed() {
        return isTamed;
    }

    public String getOwner() {
        return owner;
    }

    // Mutator (Setter)
    public void setName(String name) {
        this.name = name;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setIsTamed(boolean isTamed) {
        this.isTamed = isTamed;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void printInformation() {
        System.out.println("Name     : " + getName());
        System.out.println("Color    : " + getColor());
        System.out.println("Age      : " + getAge());
        System.out.println("Weight   : " + getWeight());
        System.out.println("Is Tamed : " + getIsTamed());
        System.out.println("Owner    : " + getOwner());
    }
}

public class Zoo {
    public static void main(String[] args) {

        // Membuat objek Lion
        Lion lion = new Lion();

        lion.setName("Setya Gantenk");
        lion.setColor("Golden");
        lion.setAge(5);
        lion.setWeight(190.5);
        lion.setIsTamed(false);
        lion.setOwner("Zoo");

        // Membuat objek Horse
        Horse horse = new Horse();

        horse.setName("Bukhori");
        horse.setColor("Black");
        horse.setAge(4);
        horse.setWeight(450.5);
        horse.setIsTamed(true);
        horse.setOwner("Michael");

        // Membuat objek Kangaroo
        Kangaroo kangaroo = new Kangaroo();

        kangaroo.setName("Dafyn");
        kangaroo.setColor("Gray");
        kangaroo.setAge(3);
        kangaroo.setWeight(65.5);
        kangaroo.setIsTamed(false);
        kangaroo.setOwner("Zoo");

        // Menampilkan informasi Lion
        System.out.println("===== LION =====");
        lion.printInformation();

        // Menampilkan informasi Horse
        System.out.println("\n===== HORSE =====");
        horse.printInformation();

        // Menampilkan informasi Kangaroo
        System.out.println("\n===== KANGAROO =====");
        kangaroo.printInformation();
    }
}