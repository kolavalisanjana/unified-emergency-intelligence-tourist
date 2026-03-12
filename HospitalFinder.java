import java.util.ArrayList;

/*
ArrayList is used to simulate nearby hospitals
*/

public class HospitalFinder {

    static ArrayList<String> hospitals = new ArrayList<>();

    // Static block runs once when program starts
    static {

        hospitals.add("City Hospital");
        hospitals.add("Metro Medical Center");
        hospitals.add("Green Valley Clinic");

    }

    public static void findHospital(){

        System.out.println("\n--- NEARBY HOSPITALS ---");

        for(String h : hospitals){

            System.out.println(h);

        }

    }
    
}