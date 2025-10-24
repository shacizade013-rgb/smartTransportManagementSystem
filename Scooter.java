package smartTransportManagementSystem;

public class Scooter implements Transport {
    private final double ratePerKm = 1;
    private final double speed = 10;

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
        System.out.println("Scooter is the most accessible transport type among available options");
        return "Speed is " + speed + " kilometer per hour, rate is " + ratePerKm;
    }
}
