public class Hospital {

    // Atribut dibuat private untuk menjaga enkapsulasi
    private String hospitalName;
    private String address;
    private Patient patient;

    // Constructor
    public Hospital(String hospitalName, String address, Patient patient) {
        this.hospitalName = hospitalName;
        this.address = address;
        this.patient = patient;
    }

    // Getter dan Setter
    public String getHospitalName() {
        return hospitalName;
    }

    public String getAddress() {
        return address;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    // Method untuk menampilkan detail rumah sakit
    public void printHospitalDetails() {
        System.out.println("Hospital Name : " + hospitalName);
        System.out.println("Address       : " + address);

        if (patient != null) {
            System.out.println("--- Patient Details ---");
            patient.printPatientDetails();
        } else {
            System.out.println("No patient data available.");
        }
    }
}
