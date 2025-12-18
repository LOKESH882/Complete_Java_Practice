package toString;

public class Car {
    String model;
    String brand;
    int year;

    public Car(String model, String brand, int year) {
        this.model = model;
        this.brand = brand;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Car [model=" + model + ", brand=" + brand + ", year=" + year + "]";
    }

    public static void main(String[] args) {
        Car c1 = new Car("Civic", "Honda", 2022);
        System.out.println(c1);
    }
}