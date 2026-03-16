import java.util.Scanner;

public class TravelDistanceCalculator {

    public static void main(String[] args) {

        // Scanner for user input
        Scanner input = new Scanner(System.in);

        // --- Fixed Values (Constants) ---
        String name = "Eric";

        // --- User Inputs ---
        System.out.println("=== Travel Distance Calculator ===");
        System.out.println("Welcome, " + name + "!");

        System.out.print("Enter the starting city: ");
        String startCity = input.nextLine();

        System.out.print("Enter the via/stop city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter the final destination city: ");
        String finalCity = input.nextLine();

        System.out.print("Enter distance from " + startCity + " to " + viaCity + " (km): ");
        double distanceFromToVia = input.nextDouble();
        input.nextLine(); // clears leftover newline

        System.out.print("Enter distance from " + viaCity + " to " + finalCity + " (km): ");
        double distanceViaToFinalCity = input.nextDouble();
        input.nextLine(); // clears leftover newline

        // --- Result Calculation ---
        double totalDistance = distanceFromToVia + distanceViaToFinalCity;

        // --- Output ---
        System.out.println("\n=== Trip Summary for " + name + " ===");
        System.out.println("Route         : " + startCity + " → " + viaCity + " → " + finalCity);
        System.out.println("Leg 1 Distance: " + distanceFromToVia + " km");
        System.out.println("Leg 2 Distance: " + distanceViaToFinalCity + " km");
        System.out.println("Total Distance: " + totalDistance + " km");

        input.close();
    }
}