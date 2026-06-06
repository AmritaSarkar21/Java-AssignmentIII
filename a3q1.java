class Vehicle {
    String brand, model;
    int year;
    Vehicle(String b, String m, int y) {
        brand = b; model = m; year = y;
    }
    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}

class Car extends Vehicle {
    String fuelType;
    Car(String b, String m, int y, String f) {
        super(b, m, y);
        fuelType = f;
    }
    void display() {
        super.display();
        System.out.println("Fuel Type: " + fuelType);
    }
}

class LuxuryCar extends Car {
    String feature;
    LuxuryCar(String b, String m, int y, String f, String feat) {
        super(b, m, y, f);
        feature = feat;
    }
    void display() {
        super.display();
        System.out.println("Feature: " + feature);
    }
}

public class a3q1 {
    public static void main(String args[]) {
        LuxuryCar lc = new LuxuryCar("Tesla", "Model S", 2023, "Electric", "Autopilot");
        lc.display();
    }
}