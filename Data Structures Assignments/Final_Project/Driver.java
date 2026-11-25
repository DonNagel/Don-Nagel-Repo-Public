package Final_Project;

import java.util.Scanner;
import java.util.ArrayList;
public class Driver {
    public static void main(String[] args) {
        System.out.println("Welcome to the Space Scheduler Program!\nSchedule, create, sort, and manage the spaces in your  school or office with ease!");
        boolean running = true;
        RoomBuilder roomBuilder = new RoomBuilder();
        while (running) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Please peruse commands with 'help', or type 'exit' to exit the program.");
            String input = scanner.nextLine();
            input = input.toLowerCase();
            switch(input) {
                case ("help"):
                    System.out.println("addRoom - adds a room with roomNum, capacity, and a list of flags.\nremoveRoom - To be implemented\nscheduleEent - To be implemented.");
                    System.out.print("removeEvent - To be implemented.\nlistRooms - Lists all rooms by room number, including capacity and flags.\nlistEvents - to be implemented.\nexit - Quits program.");
                    scanner.close();
                    break;
                case ("addroom"):
                    roomBuilder.inputArgs();
                    scanner.close();
                    break;
                case ("removeroom"):
                    //to be implemented.
                    scanner.close();
                    break;
                case ("scheduleevent"):
                    //To be implemented.
                    scanner.close();
                    break;
                case ("removeevent"):
                    //to be implemented.
                    scanner.close();
                    break;
                case ("listrooms"):
                    System.out.println(roomBuilder.toString());
                    scanner.close();
                    break;
                case ("listevents"):
                    //to be implemented.
                    scanner.close();
                    break;
                case ("exit"):
                    System.out.println("Exiting program, have a good day.");
                    scanner.close();
                    running = false;
                
            }
            scanner.close();
        }
    }
}
