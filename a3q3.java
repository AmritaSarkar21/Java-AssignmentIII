abstract class Payment {
    String transactionID;
    double amount;
    Payment(String id, double amt) {
        transactionID = id; amount = amt;
    }
    abstract void processPayment();
}

class CreditCardPayment extends Payment {
    CreditCardPayment(String id, double amt) { super(id, amt); }
    void processPayment() {
        double fee = amount * 0.02;
        System.out.println("Credit Card: $" + (amount + fee) + " with 2% fee");
    }
}

class PayPalPayment extends Payment {
    PayPalPayment(String id, double amt) { super(id, amt); }
    void processPayment() {
        double fee = amount * 0.03;
        System.out.println("PayPal: $" + (amount + fee) + " with 3% fee");
    }
}

public class a3q3 {
    public static void main(String args[]) {
        Payment p1 = new CreditCardPayment("TXN001", 1000);
        Payment p2 = new PayPalPayment("TXN002", 1000);
        p1.processPayment();
        p2.processPayment();
    }
}