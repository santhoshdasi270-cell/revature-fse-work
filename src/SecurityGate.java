public class SecurityGate {
    public static void main(String[] args){
        //1.variable declarations and init
        String passengerName= "Dasi Santhosh";
        int passengerAge = 23;
        double passengerBaggageWeight = 18.5;
        char gender = 'M';

        System.out.println("Processing Passenger:" + passengerName);
        System.out.println("Checking baggage weight:" + passengerBaggageWeight + "kg");
        System.out.println("Passenger:" + passengerName + " is allowed to board the plane: " +passengerBaggageWeight);

    }
}
