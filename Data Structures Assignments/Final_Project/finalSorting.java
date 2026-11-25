package Final_Project;

import java.util.Comparator;
public class finalSorting<E extends Comparable<E>> {

    protected static void sortAlphabet(String[] data, int low, int high) {
        if (low < high) {
            int pi = partition(data, low, high);

            sortAlphabet(data, low, pi-1);
            sortAlphabet(data, pi+1, high);
        }
    }
    private int compareTo(String a, String b) {
        return a.compareTo(b);
    }
    private static int partition(String[] data, int low, int high) {
        String pivot = data[high];
        int i = low -1;

        for (int j = low; j <= high-1; j++) {
            if ((data[j].compareTo(pivot)) < 0) {
                i++;
                swapAlphabet(data,i,j);
            }
        }
        swapAlphabet(data, i+1, high);
        return i+1;

    }
    private static void swapAlphabet(String[] data, int i, int j) {
        String temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }
}
