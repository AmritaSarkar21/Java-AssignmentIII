class Product {
    String productName;
    double price;
    Product(String n, double p) {
        productName = n; price = p;
    }
    void display() {
        System.out.println("Product Name: " + productName);
        System.out.println("Price: $" + price);
    }
}

class Electronics extends Product {
    int warrantyPeriod;
    Electronics(String n, double p, int w) {
        super(n, p);
        warrantyPeriod = w;
    }
    void display() {
        super.display();
        System.out.println("Warranty: " + warrantyPeriod + " year");
    }
}

class Smartphone extends Electronics {
    int batteryLife;
    Smartphone(String n, double p, int w, int b) {
        super(n, p, w);
        batteryLife = b;
    }
    void display() {
        super.display();
        System.out.println("Battery Life: " + batteryLife + " hours");
    }
}

public class a3q2 {
    public static void main(String args[]) {
        Smartphone sp = new Smartphone("iPhone 14", 999, 1, 20);
        sp.display();
    }
}