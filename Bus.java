package smartTransportManagementSystem;

public class Bus implements Transport {
    private final double ratePerKm = 0.5;
    private final double speed = 40.0;

    @Override
    public double calculateFare(double distance) {
        return distance * ratePerKm;
    }

    @Override
    public double calculateFare(double distance, int passengers){
        return distance * ratePerKm * passengers;
    }

    @Override
    public double calculateTime(double distance) {
        return distance / speed;
    }

    @Override
    public String getTransportInfo() {
        System.out.println("Bus is the cheapest transport type among available options");
        return "Speed is: " + speed + " kilometer per hour, rate is: " + ratePerKm;
    }
}
