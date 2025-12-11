package tyapachka;

public class LabClassUI {
    public static void main(String[] args) {
        Student[] students = {
                new Student(123, "Alice", 3.8),
                new Student(101, "Bob", 3.5),
                new Student(456, "Charlie", 4.0),
                new Student(222, "David", 2.9)
        };

        System.out.println("До сортировки:");
        printArray(students);

        insertionSort(students);

        System.out.println("\nПосле сортировки вставками (по ID):");
        printArray(students);
    }

    public static void insertionSort(Student[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Student current = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].compareTo(current) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = current;
        }
    }

    public static void printArray(Student[] arr) {
        for (Student s : arr) {
            System.out.println(s);
        }
    }
}