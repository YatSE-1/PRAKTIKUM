package Horse;

public class Horse {
    public String name;
    public String color;
    public int age;
    public double weight;
    public boolean isTamed;
    public String owner;

    public void printInformation() {
        System.out.println("Nama Kuda   : " + name);
        System.out.println("Warna       : " + color);
        System.out.println("Usia        : " + age + " tahun");
        System.out.println("Berat       : " + weight + " kg");
        System.out.println("Jinak       : " + isTamed);
        System.out.println("Pemilik     : " + owner);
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
        owner = null;
        isTamed = false;
        System.out.println(name + " telah dilepaskan.");
    }
}