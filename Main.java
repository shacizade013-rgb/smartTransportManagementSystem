package smartTransportManagementSystem;

public class Main {
    void main() {
        TransportType userChoice = TransportType.TAXI;
        double distance = 20.0;
        int passengers = 2;

        Transport transport = TransportManager.getTransport(userChoice);
        System.out.println("Transport info: " + transport.getTransportInfo());
        System.out.println("Fare for " + passengers + " passenger(s): " + transport.calculateFare(distance, passengers));
        System.out.println("Estimated time: " + transport.calculateTime(distance) + " hours");
    }
}