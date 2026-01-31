package week5.encapsulation.patientRecord;

import week5.encapsulation.emoloyeeManagement.Employee;

public class Main {
    public static void main(String[] args) {
        Patient p = new Patient();
        p.setName("Bipin");
        p.setMedicalHistory("fit and fine", "doctor");
        System.out.println("Name: " + p.getName());
        System.out.println("Medical History:" + p.getMedicalHistory());


    }
}
