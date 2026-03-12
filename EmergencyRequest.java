import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/*
Queue is used because emergency requests are processed
in FIFO order (First In First Out)
*/

public class EmergencyRequest {

    static Queue<String> requests = new LinkedList<>();

    public static void addRequest(){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Emergency Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        String request = type + " at " + location;

        // Adding request to queue
        requests.add(request);

        System.out.println("Emergency Request Added Successfully!");

    }

}