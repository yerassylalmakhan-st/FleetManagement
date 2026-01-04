public abstract class Vehicle {

    protected int id;
    protected static int idGen = 1;
    protected String model;
    protected int year;
    protected double basePrice;

    public Vehicle(String model, int year, double basePrice) {
        this.id = idGen;
        idGen++;

        this.model = model;
        this.year = year;
        this.basePrice = basePrice;
    }

    public abstract double calculateInsuranceFee();

    public String toString() {
        return "ID: " + id +
                ", Model: " + model +
                ", Year: " + year +
                ", Price: " + basePrice;
    }
}
