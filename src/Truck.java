public class Truck implements Vehicle, TruckVehicle {

    private String make;
    private String model;
    private int year;
    private double cargoCapacity;
    private String transmission;

    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }

    public void setMake(String make) { this.make = make; }
    public void setModel(String model) { this.model = model; }
    public void setYear(int year) { this.year = year; }

    public void setCargoCapacity(double capacity) { this.cargoCapacity = capacity; }
    public double getCargoCapacity() { return cargoCapacity; }

    public void setTransmission(String transmission) { this.transmission = transmission; }
    public String getTransmission() { return transmission; }
}