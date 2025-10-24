package smartTransportManagementSystem;

public class TransportManager {

    public static Transport getTransport(TransportType type) {

        return switch (type) {
            case BUS -> new Bus();
            case TAXI -> new Taxi();
            case BICYCLE -> new Bicycle();
            case SCOOTER -> new Scooter();
            default -> null;
        };
    }
}

