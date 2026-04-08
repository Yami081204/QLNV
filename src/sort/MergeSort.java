package sort;

import model.Employee;
import java.util.*;

public class MergeSort {

    public static void sort(List<Employee> list, Comparator<Employee> comp) {

        if (list.size() > 1) {

            int mid = list.size() / 2;

            List<Employee> left = new ArrayList<>(list.subList(0, mid));
            List<Employee> right = new ArrayList<>(list.subList(mid, list.size()));

            sort(left, comp);
            sort(right, comp);

            merge(list, left, right, comp);
        }
    }

    private static void merge(List<Employee> list,
                              List<Employee> left,
                              List<Employee> right,
                              Comparator<Employee> comp) {

        int i = 0, j = 0, k = 0;

        while (i < left.size() && j < right.size()) {
            if (comp.compare(left.get(i), right.get(j)) <= 0)
                list.set(k++, left.get(i++));
            else
                list.set(k++, right.get(j++));
        }

        while (i < left.size())
            list.set(k++, left.get(i++));

        while (j < right.size())
            list.set(k++, right.get(j++));
    }
}