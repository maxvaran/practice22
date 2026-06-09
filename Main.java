import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.Duration;

public class Main {

    static int[] mergeSort(int[] array, int choice) {
        if (array.length <= 1) {
            return array;
        }

        int middle = array.length / 2;

        int[] left = new int[middle];
        int[] right = new int[array.length - middle];

        for (int i = 0; i < middle; i++) {
            left[i] = array[i];
        }

        for (int i = middle; i < array.length; i++) {
            right[i - middle] = array[i];
        }

        left = mergeSort(left, choice);
        right = mergeSort(right, choice);

        return merge(left, right, choice);
    }

    static int[] merge(int[] left, int[] right, int choice) {
        int[] result = new int[left.length + right.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.length && j < right.length) {
            if (choice == 1) {
                if (left[i] <= right[j]) {
                    result[k] = left[i];
                    i++;
                } else {
                    result[k] = right[j];
                    j++;
                }
            } else {
                if (left[i] >= right[j]) {
                    result[k] = left[i];
                    i++;
                } else {
                    result[k] = right[j];
                    j++;
                }
            }

            k++;
        }

        while (i < left.length) {
            result[k] = left[i];
            i++;
            k++;
        }

        while (j < right.length) {
            result[k] = right[j];
            j++;
            k++;
        }

        return result;
    }

    static int[] countingSort(int[] array, int min, int max, int choice) {
        int[] count = new int[max - min + 1];
        int[] result = new int[array.length];

        for (int i = 0; i < array.length; i++) {
            count[array[i] - min]++;
        }

        int index = 0;

        if (choice == 1) {
            for (int i = 0; i < count.length; i++) {
                while (count[i] > 0) {
                    result[index] = i + min;
                    index++;
                    count[i]--;
                }
            }
        } else {
            for (int i = count.length - 1; i >= 0; i--) {
                while (count[i] > 0) {
                    result[index] = i + min;
                    index++;
                    count[i]--;
                }
            }
        }

        return result;
    }

    static void quickSort(int[] array, int low, int high, int choice) {
        if (low < high) {
            int pivotIndex = partition(array, low, high, choice);

            quickSort(array, low, pivotIndex - 1, choice);
            quickSort(array, pivotIndex + 1, high, choice);
        }
    }

    static int partition(int[] array, int low, int high, int choice) {
        int pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (choice == 1) {
                if (array[j] <= pivot) {
                    i++;

                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            } else {
                if (array[j] >= pivot) {
                    i++;

                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }

        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Будь ласка, введіть кількість елементів -> ");
        int count = scanner.nextInt();

        System.out.print("Будь ласка, введіть мінімальне значення -> ");
        int min = scanner.nextInt();

        System.out.print("Будь ласка, введіть максимальне значення -> ");
        int max = scanner.nextInt();

        System.out.print("Спосіб сортування (1 - за зростанням, 2 - за спаданням) -> ");
        int choice = scanner.nextInt();

        if (count <= 0) {
            System.out.println("Помилка: кількість елементів повинна бути більше 0");
            return;
        }

        if (min > max) {
            System.out.println("Помилка: мінімальне значення не може бути більше максимального");
            return;
        }

        if (choice != 1 && choice != 2) {
            System.out.println("Помилка: потрібно вибрати 1 або 2");
            return;
        }

        int[] array = new int[count];

        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(max - min + 1) + min;
        }

        int[] mergeArray = Arrays.copyOf(array, array.length);
        int[] countingArray = Arrays.copyOf(array, array.length);
        int[] quickArray = Arrays.copyOf(array, array.length);

        System.out.println("+++++++++++++++++++++");
        System.out.println("Початковий масив:");
        System.out.println(Arrays.toString(array));
        System.out.println("+++++++++++++++++++++");

        LocalTime startMerge = LocalTime.now();
        mergeArray = mergeSort(mergeArray, choice);
        LocalTime endMerge = LocalTime.now();

        LocalTime startCounting = LocalTime.now();
        countingArray = countingSort(countingArray, min, max, choice);
        LocalTime endCounting = LocalTime.now();

        LocalTime startQuick = LocalTime.now();
        quickSort(quickArray, 0, quickArray.length - 1, choice);
        LocalTime endQuick = LocalTime.now();

        Duration mergeDuration = Duration.between(startMerge, endMerge);
        Duration countingDuration = Duration.between(startCounting, endCounting);
        Duration quickDuration = Duration.between(startQuick, endQuick);

        System.out.println("=====================");
        System.out.println("Сортування злиттям:");
        System.out.println(Arrays.toString(mergeArray));
        System.out.printf("Час сортування злиттям: %d мс (%d нс)%n",
                mergeDuration.toMillis(), mergeDuration.toNanos());

        System.out.println("=====================");
        System.out.println("Сортування підрахунками:");
        System.out.println(Arrays.toString(countingArray));
        System.out.printf("Час сортування підрахунками: %d мс (%d нс)%n",
                countingDuration.toMillis(), countingDuration.toNanos());

        System.out.println("=====================");
        System.out.println("Швидке сортування:");
        System.out.println(Arrays.toString(quickArray));
        System.out.printf("Час швидкого сортування: %d мс (%d нс)%n",
                quickDuration.toMillis(), quickDuration.toNanos());

        scanner.close();
    }
}