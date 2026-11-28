package Final_Project;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Set;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.PrintWriter;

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
                String[] array = tempFlags.toArray(new String[0]);
                finalSorting.sortAlphabet(array, 0, tempFlags.size()-1);
                flagObjects.add(tempCapacity);
                for (Object o : array) {
                    flagObjects.add(o);
                }
                output.put(tempRoomNum,flagObjects);
                tempFlags.clear();
                flagObjects.clear();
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
            } else {}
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

    protected String removeRoom(String roomNum) {
        //Had to get help with a tutorial since you can't just 'delete' a line in the middle of a file.
        ArrayList<String> keys = new ArrayList<>(readRooms().keySet());
        int target = keys.indexOf(roomNum);
        int line = 0;
        String currentLine;
        String output = null;


        File oldFile = new File("roomsData.txt");
        File newFile = new File("tempFile.txt");
        try{
            FileWriter myWriter = new FileWriter(newFile,true);
            BufferedWriter bWriter = new BufferedWriter(myWriter);
            PrintWriter pWriter = new PrintWriter(bWriter);

            FileReader myReader = new FileReader(oldFile);
            BufferedReader bReader = new BufferedReader(myReader);

            while((currentLine = bReader.readLine()) != null) {
                line++;;

                if(target != line) {
                    pWriter.println(currentLine);
                }else if(target == line) {
                    output = currentLine;
                }
            }
            pWriter.flush();
            pWriter.close();
            myReader.close();
            bReader.close();
            bWriter.close();
            myWriter.close();

            oldFile.delete();
            File dump = new File("roomsData.txt");
            newFile.renameTo(dump);

        }catch(FileNotFoundException e ) {
            return ("File not found");
        } catch(IOException e) {
            return ("Error on write.");
        }

        return output;
    }
    public String toString() {
        HashMap<String, ArrayList<Object>> map = new HashMap<String, ArrayList<Object>>();
        map = readRooms();
        String data = "";
        data+=("Room Number, Capacity, Flags\n");
        System.out.println(map.keySet());
        System.out.println(map.values());
        for(String s : map.keySet()) {
            System.out.println(s);
            data += s;
            for(Object o : map.get(s)) {
                data += ","+o;
            }
            data += "\n";
        }
        return data;
    }

}

