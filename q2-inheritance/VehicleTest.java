
// Name: Owiredu Gabriel
// Student ID: 22445938
// Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {

        Vehicle[] vehicles = {
                new Vehicle("GR-1000-24", 15, 10.0),
                new Trotro("GR-2000-24", 18, 5.0, "Madina - Legon"),
                new Taxi("GR-3000-24", 0, true),
                new IntercityBus("GR-4000-24", 45, 30.0, "STC"),
                new VipBus("GR-5000-24", 35, 50.0, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("20 km Fare: GHS %.2f%n",
                    vehicle.calculateFare(20));
            System.out.println();
        }
    }
}
