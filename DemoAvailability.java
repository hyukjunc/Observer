package observer;
import options.decorator.Room;

public final class DemoAvailability {
    public static void main(String[] args) {
        ReservationSystem reservation = new ReservationSystem();

        reservation.addObserver(new SmsNotifier("010-1234-5678"));
        reservation.addObserver(new EmailNotifier("admin@room.com"));
        Room room1 = new Room("D-102", 3, 30000);
        reservation.addRoom(room1);
        Room room2 = new Room("D-101", 2, 25000);
        reservation.addRoom(room2);
        reservation.reserve("D-101"); 
        reservation.reserve("D-102");
        reservation.cancel("D-101");
        reservation.reserve("D-101"); 
        reservation.cancel("D-101");  
    }
}