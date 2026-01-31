package week5.encapsulation.patientRecord;

public class Patient {
    private String name;
    private String medicalHistory;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory, String role) {
        if (role.equalsIgnoreCase("doctor")){
            this.medicalHistory = medicalHistory;
        }
        else{
            System.out.println("Not Authorized");
        }
    }
}
