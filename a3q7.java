class Flight {
    String flightNumber, destination;
    double price;
    Flight(String fn, String dest, double p) {
        flightNumber = fn; destination = dest; price = p;
    }
    void getDetails() {
        System.out.println(flightNumber + " to " + destination + " - $" + price);
    }
}

class Hotel {
    String hotelName, location;
    double price;
    Hotel(String n, String loc, double p) {
        hotelName = n; location = loc; price = p;
    }
    void getDetails() {
        System.out.println(hotelName + ", " + location + " - $" + price);
    }
}

class Booking {
    void bookFlight(Flight f) {
        System.out.print("Flight booked: "); f.getDetails();
    }
    void bookHotel(Hotel h) {
        System.out.print("Hotel booked: "); h.getDetails();
    }
}

public class a3q7 {
    public static void main(String args[]) {
        Flight f = new Flight("AI101", "Delhi", 5000);
        Hotel h = new Hotel("Taj", "Mumbai", 8000);
        Booking b = new Booking();
        b.bookFlight(f);
        b.bookHotel(h);
    }
}