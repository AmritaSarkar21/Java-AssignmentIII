interface UPIPayment {
    void payViaUPI();
}
interface CardPayment {
    void payViaCard();
}

class OnlinePayment implements UPIPayment, CardPayment {
    public void payViaUPI() { System.out.println("Paid using UPI"); }
    public void payViaCard() { System.out.println("Paid using Card"); }
}

public class a3q5 {
    public static void main(String args[]) {
        OnlinePayment op = new OnlinePayment();
        op.payViaUPI();
        op.payViaCard();
    }
}