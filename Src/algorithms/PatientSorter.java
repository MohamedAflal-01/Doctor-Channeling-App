package Src.algorithms;

import java.util.List;
import java.util.ArrayList;

import Src.models.Patient;

public abstract class PatientSorter {
    
    //abstract methode for sorting patient record
    public abstract ArrayList<Patient> sortPatients(
        List<Patient> patients
    );

    //common method for displaying sorted patient record
    public void displaySortedPatients(List<Patient> patients){

        if(patients == null || patients.isEmpty()){
            System.out.println("No patients records available.");
            return;
        }

        System.out.println("\n========== SORTED PATIENT RECORDS ==========");
        System.out.println("Age: Ascending Order");
        System.out.println("===========================================");

        for(Patient patient : patients){

            System.out.println("Patient ID: " + patient.getPatientId());
            System.out.println("Patient Name: " + patient.getName());
            System.out.println("Patient Age: " + patient.getAge());

            System.out.println("============================================");
        }
    }
}
