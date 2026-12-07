package Kangaroo;

public class Kangaroo {
    public String name;
    public String color;
    public int age;
    public double weight;
    public boolean isTamed;
    public String owner;

    public void printInformation() {
        System.out.println("Nama Kanguru : " + name);
        System.out.println("Warna        : " + color);
        System.out.println("Usia         : " + age + " tahun");
        System.out.println("Berat        : " + weight + " kg");
        System.out.println("Jinak        : " + isTamed);
        System.out.println("Pemilik      : " + owner);
    }

    public void adopt(String o) {
        owner = o;
        isTamed = true;
        System.out.println(name + " telah diadopsi oleh " + owner);
    }

    public boolean isTamed() {
        return isTamed;
    }

    public void release() {
        System.out.println(name + " telah dilepaskan.");
        owner = null;
        isTamed = false;
    }
}