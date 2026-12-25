// Name: Appiah Kwame Oheneba Agyabinti
// Student ID: 22449802
// Question 2 - Inheritance

public class VehicleTest {
    public static void main(String[] args) {

        Vehicle[] vehicles = {
                new Vehicle("GR-1001-24", 5, 10.00),
                new Trotro("GR-2002-24", 15, 5.00, "Madina - Accra"),
                new Taxi("GR-3003-24", 15.00, true),
                new Taxi("GR-3004-24", 15.00, false),
                new IntercityBus("GR-4004-24", 50, 30.00, "STC"),
                new VipBus("GR-5005-24", 45, 30.00, "VIP", true),
                new VipBus("GR-5006-24", 45, 30.00, "VIP", false)
        };

        double km = 20;

        System.out.println("VEHICLE FARE TESTS");
        System.out.println("Distance: " + km + " km");

        for (Vehicle vehicle : vehicles) {
            System.out.println();
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare: GHS %.2f%n",
                    vehicle.calculateFare(km));
        }

        System.out.println("\nGETTER TESTS");

        IntercityBus bus = new IntercityBus(
                "GR-6006-24", 50, 30.00, "STC");

        System.out.println("Registration: "
                + bus.getRegistrationNumber());
        System.out.println("Capacity: " + bus.getCapacity());
        System.out.println("Company: " + bus.getCompany());

        System.out.println("\nZERO DISTANCE TEST");

        for (Vehicle vehicle : vehicles) {
            System.out.printf("%s: GHS %.2f%n",
                    vehicle.getRegistrationNumber(),
                    vehicle.calculateFare(0));
        }
    }
}