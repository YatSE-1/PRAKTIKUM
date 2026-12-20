public class StudentRecord {
    private String name;
    private String address;
    private int age;
    private double mathGrade;
    private double englishGrade;
    private double scienceGrade;
    private static int studentCount = 0;

    // Constructor
    public StudentRecord() {
        studentCount++;
    }

    // Getter dan Setter Nama
    public String getName() {
        return name;
    }

    public void setName(String temp) {
        name = temp;
    }

    // Getter dan Setter Alamat
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Getter dan Setter Umur
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Setter Nilai
    public void setMathGrade(double mathGrade) {
        this.mathGrade = mathGrade;
    }

    public void setEnglishGrade(double englishGrade) {
        this.englishGrade = englishGrade;
    }

    public void setScienceGrade(double scienceGrade) {
        this.scienceGrade = scienceGrade;
    }

    // Menghitung rata-rata nilai
    public double getAverage() {
        return (mathGrade + englishGrade + scienceGrade) / 3;
    }

    // Mengambil jumlah siswa
    public static int getStudentCount() {
        return studentCount;
    }

    // Main Method
    public static void main(String[] args) {

        StudentRecord siswa1 = new StudentRecord();

        siswa1.setName("Andi");
        siswa1.setAddress("Bandung");
        siswa1.setAge(20);
        siswa1.setMathGrade(85);
        siswa1.setEnglishGrade(90);
        siswa1.setScienceGrade(80);

        System.out.println("Nama: " + siswa1.getName());
        System.out.println("Alamat: " + siswa1.getAddress());
        System.out.println("Umur: " + siswa1.getAge());
        System.out.println("Rata-rata Nilai: " + siswa1.getAverage());
        System.out.println("Jumlah Siswa: " + StudentRecord.getStudentCount());
    }
}