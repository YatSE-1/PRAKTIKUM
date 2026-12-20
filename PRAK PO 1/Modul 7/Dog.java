public class Dog {
    private int weight;
    public Dog() {
        weight = 42;
    }
    public int getWeight() {
        return weight;
    }
    public void setWeight(int newWeight) {
        weight = newWeight;
    }
    public static void main(String[] args) {
        Dog dog = new Dog();
        System.out.println("Berat awal: " + dog.getWeight());
        dog.setWeight(50);
        System.out.println("Berat baru: " + dog.getWeight());
    }
}