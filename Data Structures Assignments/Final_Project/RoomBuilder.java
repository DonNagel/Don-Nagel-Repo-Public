package Final_Project;

import java.util.ArrayList;
import java.util.LinkedList;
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
import java.util.Deque;
import java.util.Queue;

public class RoomBuilder {
    private String roomNum;
    private int capacity;
    private Queue<String> flags;
    private Deque<String> undoStack;
    private HashMap<String,ArrayList<String>> internalMap;

    public RoomBuilder() {
        this.roomNum = null;
        this.capacity = -1;
        this.flags = new LinkedList<String>();
        this.undoStack = new LinkedList<String>();
        this.internalMap = readRooms();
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
            this.flags.offer(s);
        }
        writeRoom();
    }

    public boolean undoInputArgs() {
        String roomNum = undoStack.pop();
        boolean success = false;
        deleteRoom(roomNum);
        if(containsRoom(roomNum)!=false){
            success = true;
        }
        return success;
    }

    protected HashMap<String, ArrayList<String>> readRooms() {
        File myFile = new File("roomsData.txt");
        HashMap<String, ArrayList<String>> output = new HashMap<String, ArrayList<String>>();
        ArrayList<String> flagObjects;
        String tempRoomNum = null;
        int tempCapacity = -1;
        ArrayList<String> tempFlags = new ArrayList<String>();
        try (Scanner myReader = new Scanner(myFile)) {
            if (myReader.hasNextLine()) {
                myReader.nextLine();
            }
            while(myReader.hasNextLine()) {
                flagObjects = new ArrayList<String>();
                String line = myReader.nextLine();
                String[] dataList = line.split(",");
                tempRoomNum=dataList[0];
                tempCapacity=Integer.parseInt(dataList[1]);
                int i = 2;
                flagObjects.add(Integer.toString(tempCapacity));
                while(i < dataList.length) {
                    tempFlags.add(dataList[i]);
                    i++;
                }
                String[] array = tempFlags.toArray(new String[0]);
                finalSorting.sortAlphabet(array, 0, tempFlags.size()-1);

                for (String o : array) {
                    flagObjects.add(o);
                }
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
        HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
        HashSet<String> roomNums = new HashSet<String>();

        protected HashSet<String> getIDs() {
            return roomNums;
        }
        protected HashMap<String, ArrayList<String>> getMap() {
            return map;
        }

    }

    private int writeRoom() {
        File myFile = new File("roomsData.txt");
        boolean newFile = false;
        ArrayList<String> temp = new ArrayList<String>();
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
            temp.add(Integer.toString(this.capacity));
            for (String s : this.flags) {
                temp.add(s);
            }
            this.internalMap.put(roomNum,temp);
        } catch (Exception e) {
            System.out.println("Error occurred while writing to file.");
            return -1;
        }
        this.undoStack.add(this.roomNum);
        this.roomNum=null;
        this.capacity=-1;
        this.flags.clear();
        return 1;
    }

    protected String removeRoom() {
        Scanner inputScanner = new Scanner(System.in);
        String output = null;
        System.out.println("Please enter the room number you want to remove, as it appears in the list.");
        String input = inputScanner.nextLine();
        if(deleteRoom(input)) {
            this.internalMap.remove(input);
            output = this.undoStack.peek();
        }
        return output;
    }

    protected boolean undoRemoveRoom() {
        String data = undoStack.pop();
        String[] dataArray = data.split(".");
        this.roomNum = dataArray[0];
        this.capacity = Integer.parseInt(dataArray[1]);
        this.flags.clear();
        for(int i=2; i < dataArray.length; i++) {
            this.flags.add(dataArray[i]);
        }
        writeRoom();
        return containsRoom(this.roomNum);
    }
    private boolean deleteRoom(String input) {
        //Had to get help with a tutorial since you can't just 'delete' a line in the middle of a file.
        ArrayList<String> keyList = new ArrayList<>(this.internalMap.keySet());
        System.out.println(keyList);
        System.out.println(input);
        int target = (keyList.indexOf(input)+2);
        System.out.println(target);
        int line = 0;
        String currentLine;
        String output = null;

        if (target == 1) {
            return false;
        }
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
                System.out.println(line);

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
            System.out.println("Error, File not found, quitting action.");
            return false;
        } catch(IOException e) {
            System.out.println("Error, IOException, "+e);
            return (false);
        }
        this.undoStack.add(output);
        return true;

    }
    public String getRoom(String roomNum) {
        String output = null;
        if(this.internalMap.containsKey(roomNum)==true) {
        output=roomNum;
        for (String o : internalMap.get(roomNum)) {
            output+=", "+o;
        }
        } else {
            output = "Room not found, please check spelling.";
        }
        return output;
    }
    public boolean containsRoom(String roomNum) {
        if(this.internalMap.containsKey(roomNum)==true) {
            return true;
        } else {
            return false;
        }
    }
    public String toString() {
        HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
        map = readRooms();
        String data = "";
        data+=("Room Number, Capacity, Flags\n");
        for(String s : map.keySet()) {
            data += s;
            for(String o : map.get(s)) {
                data += ","+o;
            }
            data += "\n";
        }
        return data;
    }

}

