class Point {
    private int x;
    private int y;
    private int z;

  
    public Point(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

   
    public void geser(int dx, int dy, int dz) {
        x += dx;
        y += dy;
        z += dz;
    }

   
    public void geser(int dx) {
        x += dx;
    }


    public void geser(int dx, int dy) {
        x += dx;
        y += dy;
    }


    public int getX() {
        return x;
    }


    public int getY() {
        return y;
    }


    public int getZ() {
        return z;
    }
}

public class Main {
    public static void main(String[] args) {

        Point titik = new Point(2, 3, 4);

        // Menampilkan posisi awal
        System.out.println("Posisi Awal:");
        System.out.println("X = " + titik.getX());
        System.out.println("Y = " + titik.getY());
        System.out.println("Z = " + titik.getZ());

        titik.geser(5);

        System.out.println("\nSetelah Geser X:");
        System.out.println("X = " + titik.getX());
        System.out.println("Y = " + titik.getY());
        System.out.println("Z = " + titik.getZ());

        titik.geser(2, 3);

        System.out.println("\nSetelah Geser X dan Y:");
        System.out.println("X = " + titik.getX());
        System.out.println("Y = " + titik.getY());
        System.out.println("Z = " + titik.getZ());

        titik.geser(1, 2, 3);

        System.out.println("\nSetelah Geser X, Y, dan Z:");
        System.out.println("X = " + titik.getX());
        System.out.println("Y = " + titik.getY());
        System.out.println("Z = " + titik.getZ());
    }
}