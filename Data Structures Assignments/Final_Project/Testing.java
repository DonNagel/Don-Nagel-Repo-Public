package Final_Project;

public class Testing {

    public static void main(String[] args) {
    RoomBuilder rooms = new RoomBuilder();
    System.out.println(rooms.containsRoom("A1"));
    System.out.println(rooms.getRoom("A1"));
    System.out.println(rooms.containsRoom("B1"));
    rooms.inputArgs();
    System.out.println(rooms.containsRoom("B1"));
    System.out.println(rooms.toString());
    System.out.println(rooms.undoInputArgs());
    System.out.println(rooms.toString());
    }
}
