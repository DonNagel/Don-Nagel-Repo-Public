package Hashing;

import java.util.HashMap;
import java.util.Map;

public class HashMapTest {
    public static void main(String[] args) {
        Map<String, Integer> inventory = new HashMap<>();
        inventory.put("notebook", 25);
        inventory.put("pen", 100);
        inventory.put("backpack", 8);
        inventory.put("stapler", 12);

        System.out.println(inventory.get("pen"));
        System.out.println(inventory.get("marker"));
        System.out.println(inventory.getOrDefault("marker", 0));
        inventory.put("backpack", (inventory.get("backpack")-3));
        System.out.println(inventory.get("backpack"));
        inventory.remove("stapler");
        System.out.println(inventory.size());
    }
}