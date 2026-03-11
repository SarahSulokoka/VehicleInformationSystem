public class Car implements Vehicle, CarVehicle {

    private String make;
    private String model;
    private int year;
    private int doors;
    private String fuelType;

    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }

    public void setMake(String make) { this.make = make; }
    public void setModel(String model) { this.model = model; }
    public void setYear(int year) { this.year = year; }

    public void setDoors(int doors) { this.doors = doors; }
    public int getDoors() { return doors; }

    public void setFuelType(String fuelType) { this.fuelType = fuelType; }
    public String getFuelType() { return fuelType; }
}