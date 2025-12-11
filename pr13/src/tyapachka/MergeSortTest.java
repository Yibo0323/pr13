package tyapachka;

import java.util.ArrayList;
import java.util.List;

public class MergeSortTest {
    public static void main(String[] args) {
        Student[] list1 = {
                new Student(10, "Ivan", 3.0),
                new Student(50, "Petr", 4.5)
        };
        Student[] list2 = {
                new Student(20, "Sidor", 3.5),
                new Student(5, "Alex", 2.8)
        };

        Student[] allStudents = new Student[list1.length + list2.length];
        System.arraycopy(list1, 0, allStudents, 0, list1.length);
        System.arraycopy(list2, 0, allStudents, list1.length, list2.length);

        System.out.println("Общий список до сортировки:");
        printArray(allStudents);
        mergeSort(allStudents, allStudents.length);

        System.out.println("\nОбщий список после сортировки слиянием:");
        printArray(allStudents);
    }

    public static void mergeSort(Student[] a, int n) {
        if (n < 2) {
            return;
        }
        int mid = n / 2;
        Student[] l = new Student[mid];
        Student[] r = new Student[n - mid];

        System.arraycopy(a, 0, l, 0, mid);
        System.arraycopy(a, mid, r, 0, n - mid);

        mergeSort(l, mid);
        mergeSort(r, n - mid);
        merge(a, l, r, mid, n - mid);
    }

    public static void merge(Student[] a, Student[] l, Student[] r, int left, int right) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            if (l[i].compareTo(r[j]) <= 0) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    private static void printArray(Student[] arr) {
        for (Student s : arr) {
            System.out.println(s);
        }
    }
}