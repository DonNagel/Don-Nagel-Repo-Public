package Final_Project;

import java.util.Scanner;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Deque;

public class Driver {
    
    private boolean undoFunc(Deque<Object> stack) {
        Object o = stack.peek();

        return false;
    }
    public static void main(String[] args) {
        System.out.println("Welcome to the Space Scheduler Program!\nSchedule, create, sort, and manage the spaces in your  school or office with ease!");
        Deque<Object> undoList = new LinkedList<>();
        boolean running = true;
        RoomBuilder roomBuilder = new RoomBuilder();
        Scanner scanner = new Scanner(System.in);
        while (running) {
            System.out.println("Please peruse commands with 'help', or type 'exit' to exit the program.");
            String input = scanner.nextLine();
            input = input.toLowerCase();
            switch(input) {
                case ("help"):
                    System.out.println("addRoom - adds a room with roomNum, capacity, and a list of flags.\nremoveRoom - To be implemented\nscheduleEent - To be implemented.");
                    System.out.print("removeEvent - To be implemented.\nlistRooms - Lists all rooms by room number, including capacity and flags.\nlistEvents - to be implemented.\nexit - Quits program.");
                    break;
                case ("addroom"):
                    roomBuilder.inputArgs();
                    break;
                case ("removeroom"):
                    //to be implemented.
                    break;
                case ("scheduleevent"):
                    //To be implemented.
                    break;
                case ("removeevent"):
                    System.out.println(roomBuilder.removeRoom(input));
                    break;
                case ("listrooms"):
                    System.out.println(roomBuilder.toString());
                    break;
                case ("listevents"):
                    //to be implemented.
                    break;
                case ("undo"):
                    //to be implemented.
                    break;
                case ("exit"):
                    System.out.println("Exiting program, have a good day.");
                    running = false;
                
            }
        }
        scanner.close();
    }
}
