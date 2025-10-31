public class Patient {

    // Gunakan access modifier private agar data terlindungi (encapsulation)
    private String name;
    private int recordNumber;
    private Doctor doctor;
    private String disease;

    // Constructor
    public Patient(String name, int recordNumber, Doctor doctor, String disease) {
        this.name = name;
        this.recordNumber = recordNumber;
        this.doctor = doctor;
        this.disease = disease;
    }

    // Getter dan Setter (memberikan kontrol akses terhadap atribut)
    public String getName() {
        return name;
    }

    public int getRecordNumber() {
        return recordNumber;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public String getDisease() {
        return disease;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    // Method untuk menampilkan detail pasien
    public void printPatientDetails() {
        System.out.println("Patient Name   : " + name);
        System.out.println("Record Number  : " + recordNumber);
        System.out.println("Disease        : " + disease);
        System.out.println("Doctor in Charge: " + (doctor != null ? doctor.getName() : "Not Assigned"));
    }

    // Method untuk memperbarui penyakit
    public void updateDisease(String newDisease) {
        this.disease = newDisease;
        System.out.println("Disease updated to: " + disease);
    }
}
