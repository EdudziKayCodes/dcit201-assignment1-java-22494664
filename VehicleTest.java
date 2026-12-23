public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GT-5678-23", 10.00, true),
            new IntercityBus("AS-9012-22", 50, 20.00, "STC"),
            new VipBus("GW-3456-25", 30, 20.00, "VIP Jeoun", true)
        };
        double km = 20;
        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", km, v.calculateFare(km));
        }
    }

}