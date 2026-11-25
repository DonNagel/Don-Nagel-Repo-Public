package Final_Project;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Arrays;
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
    }

    public void inputArgs() {
        System.out.println("Room Adding in progress, please input room Number:");
        Scanner inputScanner = new Scanner(System.in);
        this.roomNum = inputScanner.nextLine();
        HashSet<String> flagstemp = new HashSet<String>();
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
        //!!! IMPLEMENT DUPLICATE PREVENTION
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
        for (String s : flagstemp) {
            this.flags.add(s);
        }
        inputScanner.close();
        writeRoom();
    }

    protected HashMap<String, ArrayList<Object>> readRooms() {
        File myFile = new File("roomsData.txt");
        HashMap<String, ArrayList<Object>> output = new HashMap<String, ArrayList<Object>>();
        ArrayList<Object> flagObjects = new ArrayList<Object>();
        String tempRoomNum = null;
        int tempCapacity = -1;
        ArrayList<String> tempFlags = new ArrayList<String>();
        try (Scanner myReader = new Scanner(myFile)) {
            if (myReader.hasNextLine()) {
                myReader.nextLine();
            }
            while(myReader.hasNextLine()) {
                String line = myReader.nextLine();
                String[] dataList = line.split(",");
                tempRoomNum=dataList[0];
                tempCapacity=Integer.parseInt(dataList[1]);
                int i = 2;
                while(i < dataList.length) {
                    tempFlags.add(dataList[i]);
                    i++;
                }
                System.out.println("tempFlags="+tempFlags);
                String[] array = tempFlags.toArray(new String[0]);
                System.out.println("unsorted="+Arrays.toString(array));
                finalSorting.sortAlphabet(array, 0, tempFlags.size()-1);
                System.out.println("sorted:"+Arrays.toString(array));
                flagObjects.add(tempCapacity);
                flagObjects.add(array);
                System.out.println("FlagObjects="+flagObjects);
                output.put(tempRoomNum,flagObjects);
                tempFlags.clear();
            }


            return output;

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
            return null;
        }


    }

    protected class Rooms {
        HashMap<String, ArrayList<Object>> map = new HashMap<String, ArrayList<Object>>();
        HashSet<String> roomNums = new HashSet<String>();

        protected HashSet<String> getIDs() {
            return roomNums;
        }
        protected HashMap<String, ArrayList<Object>> getMap() {
            return map;
        }

    }

    private int writeRoom() {
        File myFile = new File("roomsData.txt");
        boolean newFile = false;
        try {
            if (myFile.createNewFile()) {
                System.out.println("File created: " + myFile.getName());
                newFile = true;
            } else {
                System.out.println("File already exists.");
            }
        } catch (Exception e) {
            System.out.println("Error occurred while creating file.");
            return -1;
        }
        try {
            FileWriter myWriter = new FileWriter(myFile, true);
            if (newFile) {
                myWriter.write("Room_Number,Capacity,Flags\n"+this.roomNum+","+this.capacity+","+String.join(",",this.flags)+"\n");
                newFile = false;
            } else {
                myWriter.write(this.roomNum+","+this.capacity+","+String.join(",", this.flags)+"\n");
            }
                myWriter.close();
        } catch (Exception e) {
            System.out.println("Error occurred while writing to file.");
            return -1;
        }
        return 1;
    }
    public String toString() {
        HashMap<String, ArrayList<Object>> map = new HashMap<String, ArrayList<Object>>();
        map = readRooms();
        String data = "";
        data+=("Room Number, Capacity, Flags\n");
        for(String s : map.keySet()) {
            data += s+",";
            System.out.println(s);
            for(Object o : map.get(s)) {
                System.out.println(o);
                data += o+",";
            }
            data += "\n";
        }
        System.out.println(data);
        return data;
    }

}

