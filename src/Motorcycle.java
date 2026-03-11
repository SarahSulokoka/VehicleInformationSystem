public class Motorcycle implements Vehicle, MotorVehicle {

    private String make;
    private String model;
    private int year;
    private int wheels;
    private String type;

    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }

    public void setMake(String make) { this.make = make; }
    public void setModel(String model) { this.model = model; }
    public void setYear(int year) { this.year = year; }

    public void setWheels(int wheels) { this.wheels = wheels; }
    public int getWheels() { return wheels; }

    public void setMotorcycleType(String type) { this.type = type; }
    public String getMotorcycleType() { return type; }
}