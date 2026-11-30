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
        Deque<Integer> undoList = new LinkedList<>();
        boolean running = true;
        RoomBuilder roomBuilder = new RoomBuilder();
        Scanner scanner = new Scanner(System.in);
        while (running) {
            System.out.println("Please peruse commands with 'help', or type 'exit' to exit the program.");
            String input = scanner.nextLine();
            input = input.toLowerCase();
            switch(input) {
                case ("help"):
                    System.out.println("addRoom - adds a room with Room_Number, capacity, and a list of flags.\nremoveRoom - Case sensitive, removes the requeste room by Room Number.\nscheduleEent - To be implemented.");
                    System.out.print("removeEvent - To be implemented.\nlistRooms - Lists all rooms by room number, including capacity and flags.\nlistEvents - to be implemented.\nexit - Quits program.");
                    undoList.add(0);
                    break;
                case ("addroom"):
                    roomBuilder.inputArgs();
                    undoList.add(1);
                    break;
                case ("removeroom"):
                    System.out.println("Room Removed: "+roomBuilder.removeRoom("B2"));
                    undoList.add(2);
                    break;
                case ("scheduleevent"):
                    //To be implemented.
                    undoList.add(3);
                    break;
                case ("removeevent"):
                    //To be implemented.
                    undoList.add(4);
                    break;
                case ("listrooms"):
                    System.out.println(roomBuilder.toString());
                    break;
                case ("listevents"):
                    //to be implemented.
                    break;
                case ("undo"):
                    int temp = undoList.pop();
                    switch(temp){
                        case(0):
                            System.out.println("addRoom - adds a room with Room_Number, capacity, and a list of flags.\nremoveRoom - Case sensitive, removes the requeste room by Room Number.\nscheduleEent - To be implemented.");
                            System.out.print("removeEvent - To be implemented.\nlistRooms - Lists all rooms by room number, including capacity and flags.\nlistEvents - to be implemented.\nexit - Quits program.\n");
                            break;
                        case(1):
                        boolean success = roomBuilder.undoInputArgs();
                        if(success) {
                            System.out.println("Room removed");
                        } else if(!success) {
                            System.out.println("Error occured");
                        }
                        break;
                        case(2):
                            boolean success2 = roomBuilder.undoRemoveRoom();
                            if(success2) {
                            System.out.println("Room re-added.");
                        } else if(!success2) {
                            System.out.println("Error occured");
                        }
                        break;

                    }
                    break;
                case ("exit"):
                    System.out.println("Exiting program, have a good day.");
                    running = false;
                
            }
        }
        scanner.close();
    }
}
