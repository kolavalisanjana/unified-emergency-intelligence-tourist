import java.util.Scanner;
import java.util.Stack;

/*
Stack is used to store ratings
Last rating can be accessed first
*/

public class RatingSystem {

    static Stack<Integer> ratings = new Stack<>();

    public static void rateSystem(){

        Scanner sc = new Scanner(System.in);

        System.out.print("Rate System (1-5): ");

        int rating = sc.nextInt();

        ratings.push(rating);

        System.out.println("Thank you for rating!");

    }

}