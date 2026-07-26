public class OptimizedInsertionSort {

    public static void optimizedInsertionSort(int[] numbers) {

        int arraySize = numbers.length;

        for (int index = 1; index < arraySize; index++) {

            int currentValue = numbers[index];

            int insertIndex = binarySearch(numbers, currentValue, 0, index - 1);

            for (int compareIndex = index - 1; compareIndex >= insertIndex; compareIndex--) {
                numbers[compareIndex + 1] = numbers[compareIndex];
            }

            numbers[insertIndex] = currentValue;
        }
    }

    private static int binarySearch(int[] numbers, int currentValue, int startIndex, int endIndex) {

        while (startIndex <= endIndex) {

            int middleIndex = startIndex + (endIndex - startIndex) / 2;

            if (currentValue < numbers[middleIndex]) {
                endIndex = middleIndex - 1;
            } else {
                startIndex = middleIndex + 1;
            }
        }

        return startIndex;
    }

    public static void printArray(int[] numbers) {

        for (int value : numbers) {
            System.out.print(value + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int[] numbers = {37, 23, 0, 17, 12, 72, 31, 46, 100, 88, 54};

        System.out.println("Before:");
        printArray(numbers);

        optimizedInsertionSort(numbers);

        System.out.println("Sorted:");
        printArray(numbers);
    }
}