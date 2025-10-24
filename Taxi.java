package smartTransportManagementSystem;

public class Taxi implements Transport {
    private final double ratePerKm = 3;
    private final double speed = 60;

    @Override
    public double calculateFare(double distance) {
        return distance * ratePerKm;
    }

    @Override
    public double calculateFare(double distance, int passengers) {
        return distance * ratePerKm * passengers;
    }

    @Override
    public double calculateTime(double distance) {
        return distance / speed;
    }

    @Override
    public String getTransportInfo() {
        System.out.println("Taxi is the fastest transport type among available options");
        return "Speed is: " + speed + " kilometer per hour, rate is: " + ratePerKm;
    }
}
