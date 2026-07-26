public class SelectionSort {

    public static void selectionSort(int[] numbers) {

        int arraySize = numbers.length;

        for (int index = 0; index < arraySize - 1; index++) {

            int smallestIndex = index;

            for (int compareIndex = index + 1; compareIndex < arraySize; compareIndex++) {
                if (numbers[compareIndex] < numbers[smallestIndex]) {
                    smallestIndex = compareIndex;
                }
            }

            int swapValue = numbers[smallestIndex];
            numbers[smallestIndex] = numbers[index];
            numbers[index] = swapValue;
        }
    }

    public static void printArray(int[] numbers) {

        for (int value : numbers) {
            System.out.print(value + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int[] numbers = {64, 25, 12, 22, 11};

        System.out.println("Before:");
        printArray(numbers);

        selectionSort(numbers);

        System.out.println("Sorted:");
        printArray(numbers);
    }
}