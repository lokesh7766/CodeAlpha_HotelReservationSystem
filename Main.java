public class Main{

    public static void main(String[] args) {
        Room room = new Room(1, 100.00);

        System.out.println("Room: " + room.getRoomNumber());
        System.out.println("Price: Rs." + room.getPrice());
    }
}