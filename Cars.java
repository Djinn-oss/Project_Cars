package Object_Cars;

public class Cars {
    private String name;
    private String color;
    private double mileage;
    private boolean isManual;
    private int maxSpeed;
    private static int totalCars = 0;

    public Cars() {
        totalCars++;
    }

    public Cars(String name, String color, double mileage, boolean isManual, int maxSpeed) {
        this.name = name;
        this.color = color;
        this.mileage = mileage;
        this.isManual = isManual;
        this.maxSpeed =  maxSpeed;
        totalCars++;
    }

    //SETTERS
    public void setName(String name) {
        this.name = name;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public void setMileage(double mileage) {
        if (mileage >= 0) {
            this.mileage = mileage;
        }
    }
    public void setIsManual(boolean isManual) {
        this.isManual = isManual;
    }
    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }
    //GETTERS
    public String getName() {
        return this.name;
    }
    public String getColor() {
        return this.color;
    }
    public double getMileage() {
        return this.mileage;
    }
    public boolean isManual() {
        return this.isManual;
    }
    public int getMaxSpeed() {
        return this.maxSpeed;
    }
    public static int getTotalCars() {
        return totalCars;
    }

    //METHODS
    public void drive(double km) {
        if (km >= 0) {
            this.mileage += km;
        }
    }
    public double travelTime(double km) {
        return maxSpeed > 0 ? km / maxSpeed : 0; // Or we can use an if-statement
    }
}