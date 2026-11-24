package Final_Project;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;

public class RoomBuilder {
    private int id;
    private String roomNum;
    private int capacity;
    private ArrayList<String> flags;

    public RoomBuilder() {
        this.id = -1; //XXX
        this.roomNum = null;
        this.capacity = -1;
        this.flags = new ArrayList<String>();
        inputArgs();
        writeRoom();
    }

    public void inputArgs() {
        System.out.println("Room Adding in progress, please input room Number:");
        Scanner inputScanner = new Scanner(System.in);
        this.roomNum = inputScanner.nextLine();
        ArrayList<String> flagstemp = new ArrayList<String>();
        while (this.capacity == -1) {
            System.out.println("Please input room capacity:");
            try {
                int cap = inputScanner.nextInt();
                if (cap > 0) {
                    this.capacity = cap;
                } else {
                    System.out.println("Invalid capacity. Please enter a positive integer.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid integer.");
                inputScanner.next(); // Clear the invalid input
            }
        }

        System.out.println("Please input room flags, Type 'done' when finished:");
        inputScanner.nextLine();
        String flagCheck = "";
        while (!flagCheck.equalsIgnoreCase("done")) {
            flagCheck = inputScanner.nextLine();
            if (!flagCheck.equalsIgnoreCase("done")) {
                flagstemp.add(flagCheck);
            }
            else {
                System.out.println("Room flags added.");
            }
        }
        this.flags = flagstemp;

        inputScanner.close();
    }

    public String readRooms() {
        File myFile = new File("roomsData.txt");
        try (Scanner myReader = new Scanner(myFile)) {
            String data = myReader.nextLine();
            while(myReader.hasNextLine()) {
                data += "\n"+myReader.nextLine();
            }
            return data;

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
            return null;
        }

    }

    private int writeRoom() {
        File myFile = new File("roomsData.txt");
        try {
            if (myFile.createNewFile()) {
                System.out.println("File created: " + myFile.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (Exception e) {
            System.out.println("Error occurred while creating file.");
            return -1;
        }
        try {
            FileWriter myWriter = new FileWriter(myFile, true);
            myWriter.write(this.roomNum+","+this.capacity+",["+String.join(",", this.flags)+"]\n");
            myWriter.close();
        } catch (Exception e) {
            System.out.println("Error occurred while writing to file.");
            return -1;
        }
        return 1;
    }
}
