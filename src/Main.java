public class Main {
    public static void main(String[] args) {

        // Membuat objek dokter
        Doctor doctor1 = new Doctor("Dr. Andi", 101, 8500000, "Cardiology");

        // Membuat objek pasien
        Patient patient1 = new Patient("Budi Santoso", 2001, doctor1, "Heart Disease");

        // Membuat objek rumah sakit
        Hospital hospital1 = new Hospital("Sehat Sentosa Hospital", "Jl. Merdeka No. 45, Jakarta", patient1);

        // Menampilkan detail rumah sakit dan pasien
        hospital1.printHospitalDetails();

        System.out.println("\n--- Update Data ---");

        // Update data penyakit pasien
        patient1.updateDisease("Recovered");

        // Update spesialisasi dokter
        doctor1.updateSpecialization("General Medicine");

        // Terapkan bonus ke dokter
        doctor1.applyBonus();

        System.out.println("\n--- Doctor Details After Update ---");
        doctor1.printDetails();
    }
}
