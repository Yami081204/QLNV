package sort;

import model.Employee;
import java.util.Comparator;
import java.util.List;

public class QuickSort {

    public static void sort(List<Employee> list, Comparator<Employee> comp) {
        quickSort(list, 0, list.size() - 1, comp);
    }

    private static void quickSort(List<Employee> list, int low, int high, Comparator<Employee> comp) {

        if (low < high) {
            int pi = partition(list, low, high, comp);
            quickSort(list, low, pi - 1, comp);
            quickSort(list, pi + 1, high, comp);
        }
    }

    private static int partition(List<Employee> list, int low, int high, Comparator<Employee> comp) {

        Employee pivot = list.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (comp.compare(list.get(j), pivot) <= 0) {
                i++;
                Employee temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }

        Employee temp = list.get(i + 1);
        list.set(i + 1, list.get(high));
        list.set(high, temp);

        return i + 1;
    }
}