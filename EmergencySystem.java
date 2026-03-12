import java.util.Scanner;

public class EmergencySystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true){

            System.out.println("\n===== UNIFIED EMERGENCY INTELLIGENCE SYSTEM =====");
            System.out.println("1. Send Emergency Request");
            System.out.println("2. Safety Intelligence");
            System.out.println("3. Emergency Contacts");
            System.out.println("4. Nearby Hospitals");
            System.out.println("5. Admin Panel");
            System.out.println("6. Rate System");
            System.out.println("7. Exit");

            System.out.print("Choose Option: ");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    EmergencyRequest.addRequest();
                    break;

                case 2:
                    SafetyIntelligence.showSafetyTips();
                    break;

                case 3:
                    ContactManager.manageContacts();
                    break;

                case 4:
                    HospitalFinder.findHospital();
                    break;

                case 5:
                    AdminPanel.showAnalytics();
                    break;

                case 6:
                    RatingSystem.rateSystem();
                    break;

                case 7:
                    System.out.println("Exiting System...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Option");

            }

        }

    }

}