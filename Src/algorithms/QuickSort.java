package Src.algorithms;

import java.util.ArrayList;
import java.util.List;

import Src.models.Patient;

public class QuickSort extends PatientSorter{
    
    //sort patients by age in ascending order
    @Override
    public ArrayList<Patient> sortPatients(List<Patient> patients){

        //create a seperate collection
        ArrayList<Patient> sortedPatients = new ArrayList<>(patients);

        if(!sortedPatients.isEmpty()){
            quickSort(sortedPatients, 0, sortedPatients.size() - 1);
        }

        return sortedPatients;
    }

    //quick sort recursive method
    private void quickSort(ArrayList<Patient> patients, int low, int high){

        if(low < high){
            int pivotIndex = partition(patients, low, high);

            //sort left partition
            quickSort(patients, low, pivotIndex -1);

            //sort right partition
            quickSort(patients, pivotIndex +1, high);
        }
    }

    //partition method 
    private int partition(ArrayList<Patient> patients, int low, int high){

        //select the last patient as pivot
        int pivot = patients.get(high).getAge();

        int i = low-1;

        for(int j=low; j<high; j++){

            if(patients.get(j).getAge() <= pivot){
                i++;

                //swap patients
                Patient temp = patients.get(i);

                patients.set(i, patients.get(j));
                patients.set(j, temp);
            }
        }

        //place pivot in the correct position
        Patient temp = patients.get(i+1);

        patients.set(i+1, patients.get(high));
        patients.set(high, temp);

        return i+1;
    }
}
