public class Doctor {

    private static final double BONUS_RATE = 0.08; // Konstanta untuk bonus

    private String name;
    private int id;
    private double salary;
    private String specialization;

    // Constructor
    public Doctor(String name, int id, double salary, String specialization) {
        this.name = name;
        this.id = id;
        this.salary = salary;
        this.specialization = specialization;
    }

    // Method untuk menambahkan bonus ke gaji
    public void applyBonus() {
        double bonus = calculateBonus();
        salary += bonus;
        System.out.println("Bonus applied! New salary: " + salary);
    }

    // Method privat untuk menghitung bonus
    private double calculateBonus() {
        return salary * BONUS_RATE;
    }

    // Menampilkan detail dokter
    public void printDetails() {
        System.out.println("Doctor ID       : " + id);
        System.out.println("Name            : " + name);
        System.out.println("Specialization  : " + specialization);
        System.out.println("Salary          : " + salary);
    }

    // Method untuk memperbarui spesialisasi
    public void updateSpecialization(String newSpecialization) {
        this.specialization = newSpecialization;
        System.out.println("Specialization updated to: " + specialization);
    }

    // Getter dan Setter
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getSalary() {
        return salary;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
