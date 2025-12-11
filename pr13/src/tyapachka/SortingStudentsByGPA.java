package tyapachka;

import java.util.Comparator;

public class SortingStudentsByGPA implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return Double.compare(s2.getGPA(), s1.getGPA());
    }

    public static void main(String[] args) {
        Student[] students = {
                new Student(1, "Alice", 3.2),
                new Student(2, "Bob", 4.0),
                new Student(3, "Charlie", 2.5),
                new Student(4, "David", 3.9)
        };

        System.out.println("До сортировки:");
        printArray(students);

        SortingStudentsByGPA comparator = new SortingStudentsByGPA();
        quickSort(students, 0, students.length - 1, comparator);

        System.out.println("\nПосле быстрой сортировки (по GPA убывание):");
        printArray(students);
    }

    public static void quickSort(Student[] arr, int low, int high, Comparator<Student> comp) {
        if (low < high) {
            int pi = partition(arr, low, high, comp);

            quickSort(arr, low, pi - 1, comp);
            quickSort(arr, pi + 1, high, comp);
        }
    }

    private static int partition(Student[] arr, int low, int high, Comparator<Student> comp) {
        Student pivot = arr[high];
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            if (comp.compare(arr[j], pivot) <= 0) {
                i++;
                // Обмен arr[i] и arr[j]
                Student temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        Student temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    private static void printArray(Student[] arr) {
        for (Student s : arr) {
            System.out.println(s);
        }
    }
}