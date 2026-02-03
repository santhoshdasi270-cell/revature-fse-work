import java.util.Scanner;

public class SecurityGate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Passenger Name: ");
        String passengerName = sc.nextLine();
        System.out.print("Enter Passenger Age: ");
        int passengerAge = sc.nextInt();
        System.out.print("Enter Baggage Weight (in kg): ");
        double passengerBaggageWeight = sc.nextDouble();
        System.out.print("Enter Gender (M/F): ");
        char gender = sc.next().charAt(0);
        // Output
        System.out.println("\nProcessing Passenger: " + passengerName);
        System.out.println("Passenger Age: " + passengerAge);
        System.out.println("Gender: " + gender);
        System.out.println("Checking baggage weight: " + passengerBaggageWeight + " kg");
        System.out.println("Passenger " + passengerName + " is allowed to board the plane.");

        sc.close();
    }
}
