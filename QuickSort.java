public class QuickSort {

    public static void quickSort(int[] numbers, int startIndex, int endIndex) {
        if (startIndex < endIndex) {

            int pivotIndex = partition(numbers, startIndex, endIndex);

            quickSort(numbers, startIndex, pivotIndex - 1);
            quickSort(numbers, pivotIndex + 1, endIndex);
        }
    }

    private static int partition(int[] numbers, int startIndex, int endIndex) {

        int pivotValue = numbers[endIndex];
        int smallerIndex = startIndex - 1;

        for (int currentIndex = startIndex; currentIndex < endIndex; currentIndex++) {

            if (numbers[currentIndex] <= pivotValue) {

                smallerIndex++;

                int swapValue = numbers[smallerIndex];
                numbers[smallerIndex] = numbers[currentIndex];
                numbers[currentIndex] = swapValue;
            }
        }

        int swapValue = numbers[smallerIndex + 1];
        numbers[smallerIndex + 1] = numbers[endIndex];
        numbers[endIndex] = swapValue;

        return smallerIndex + 1;
    }

    public static void printArray(int[] numbers) {

        for (int value : numbers) {
            System.out.print(value + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int[] numbers = {10, 7, 8, 9, 1, 5};

        System.out.println("Before:");
        printArray(numbers);

        quickSort(numbers, 0, numbers.length - 1);

        System.out.println("Sorted:");
        printArray(numbers);
    }
}