class OutOfStockException extends Exception {
    OutOfStockException(String msg) { super(msg); }
}

class Product {
    String name;
    int stock;
    Product(String n, int s) { name = n; stock = s; }
    
    void purchase(int quantity) throws OutOfStockException {
        if(quantity > stock) {
            throw new OutOfStockException(name + " is out of stock");
        }
        stock = stock - quantity;
        System.out.println("Purchased " + quantity + " " + name);
    }
}

public class a3q8 {
    public static void main(String args[]) {
        Product p = new Product("Laptop", 0);
        try {
            p.purchase(1);
        } catch(OutOfStockException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}