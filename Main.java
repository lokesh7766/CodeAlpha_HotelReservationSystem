public class Main{

    public static void main(String[] args) {
        Room room = new Room(1, 100.00);
        StandardRoom standard = new StandardRoom(101);
        DeluxeRoom deluxe = new DeluxeRoom(201);
        Suite suite = new Suite(301);

        System.out.println("Room: " + room.getRoomNumber());
        System.out.println("Price: Rs." + room.getPrice());
             System.out.println( "standard room "+standard.getRoomNumber() + " : Rs." + standard.getPrice());
        System.out.println( "deluxe room " + deluxe.getRoomNumber() + " : Rs." + deluxe.getPrice());
        System.out.println( " suite room " +suite.getRoomNumber() + " : Rs." + suite.getPrice());
    }
}