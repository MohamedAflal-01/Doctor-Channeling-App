package Src.services;

import Src.models.Patient;

import java.util.List;
import java.util.ArrayList;

import Src.algorithms.PatientSorter;
import Src.algorithms.BubbleSort;
import Src.algorithms.QuickSort;

public class PatientSortingService {
    
    //set attributes
    private PatientService patientService;
    private PatientSorter bubbleSort;
    private PatientSorter quickSort;

    //set the constructor
    public PatientSortingService(PatientService patientService){

        this.patientService = patientService;

        bubbleSort = new BubbleSort();
        quickSort = new QuickSort();
    }

    //sorting using bubble sort
    public void sortUsingBubbleSort(){

        List<Patient> patients = patientService.getAllPatients();

        List<Patient> sortedPatients = bubbleSort.sortPatients(patients);

        bubbleSort.displaySortedPatients(sortedPatients);
    }

    //sort using quick sort
    public void sortUsingQuickSort(){

        List<Patient> patients = patientService.getAllPatients();

        List<Patient> sortedPatients = quickSort.sortPatients(patients);

        quickSort.displaySortedPatients(sortedPatients);
    }
}
