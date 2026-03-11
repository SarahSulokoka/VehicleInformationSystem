import java.util.Scanner;

public class VehicleSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {

            Car car = new Car();
            Motorcycle motorcycle = new Motorcycle();
            Truck truck = new Truck();

            System.out.println("Enter Car Information");

            System.out.print("Make: ");
            car.setMake(scanner.nextLine());

            System.out.print("Model: ");
            car.setModel(scanner.nextLine());

            System.out.print("Year: ");
            car.setYear(scanner.nextInt());

            System.out.print("Number of Doors: ");
            car.setDoors(scanner.nextInt());

            scanner.nextLine();

            System.out.print("Fuel Type: ");
            car.setFuelType(scanner.nextLine());


            System.out.println("\nEnter Motorcycle Information");

            System.out.print("Make: ");
            motorcycle.setMake(scanner.nextLine());

            System.out.print("Model: ");
            motorcycle.setModel(scanner.nextLine());

            System.out.print("Year: ");
            motorcycle.setYear(scanner.nextInt());

            System.out.print("Number of Wheels: ");
            motorcycle.setWheels(scanner.nextInt());

            scanner.nextLine();

            System.out.print("Motorcycle Type: ");
            motorcycle.setMotorcycleType(scanner.nextLine());


            System.out.println("\nEnter Truck Information");

            System.out.print("Make: ");
            truck.setMake(scanner.nextLine());

            System.out.print("Model: ");
            truck.setModel(scanner.nextLine());

            System.out.print("Year: ");
            truck.setYear(scanner.nextInt());

            System.out.print("Cargo Capacity (tons): ");
            truck.setCargoCapacity(scanner.nextDouble());

            scanner.nextLine();

            System.out.print("Transmission Type: ");
            truck.setTransmission(scanner.nextLine());


            System.out.println("\nVehicle Details");

            System.out.println("\nCar:");
            System.out.println(car.getMake() + " " + car.getModel() + " " + car.getYear());
            System.out.println("Doors: " + car.getDoors());
            System.out.println("Fuel Type: " + car.getFuelType());

            System.out.println("\nMotorcycle:");
            System.out.println(motorcycle.getMake() + " " + motorcycle.getModel() + " " + motorcycle.getYear());
            System.out.println("Wheels: " + motorcycle.getWheels());
            System.out.println("Type: " + motorcycle.getMotorcycleType());

            System.out.println("\nTruck:");
            System.out.println(truck.getMake() + " " + truck.getModel() + " " + truck.getYear());
            System.out.println("Cargo Capacity: " + truck.getCargoCapacity());
            System.out.println("Transmission: " + truck.getTransmission());

        } catch (Exception e) {

            System.out.println("Invalid input detected. Please enter correct values.");

        }

        scanner.close();
    }
}