// Clement Boateng | 22459812 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Legon to Madina"),
            new Taxi("GR-2345-24", 10.0, true),
            new IntercityBus("GR-3456-24", 40, 20.0, "City Transport"),
            new VipBus("GR-4567-24", 50, 20.0, "VIP Express", true)
        };

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println(vehicles[i].getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", vehicles[i].calculateFare(20));
        }
    }
}
