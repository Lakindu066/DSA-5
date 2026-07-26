public class MergeSort {

    public static void mergeSort(int[] numbers, int startIndex, int endIndex) {
        if (startIndex < endIndex) {

            int middleIndex = startIndex + (endIndex - startIndex) / 2;

            mergeSort(numbers, startIndex, middleIndex);
            mergeSort(numbers, middleIndex + 1, endIndex);

            merge(numbers, startIndex, middleIndex, endIndex);
        }
    }

    private static void merge(int[] numbers, int startIndex, int middleIndex, int endIndex) {

        int leftSize = middleIndex - startIndex + 1;
        int rightSize = endIndex - middleIndex;

        int[] leftArray = new int[leftSize];
        int[] rightArray = new int[rightSize];

        for (int leftIndex = 0; leftIndex < leftSize; leftIndex++) {
            leftArray[leftIndex] = numbers[startIndex + leftIndex];
        }

        for (int rightIndex = 0; rightIndex < rightSize; rightIndex++) {
            rightArray[rightIndex] = numbers[middleIndex + 1 + rightIndex];
        }

        int leftPointer = 0;
        int rightPointer = 0;
        int currentIndex = startIndex;

        while (leftPointer < leftSize && rightPointer < rightSize) {

            if (leftArray[leftPointer] <= rightArray[rightPointer]) {
                numbers[currentIndex] = leftArray[leftPointer];
                leftPointer++;
            } else {
                numbers[currentIndex] = rightArray[rightPointer];
                rightPointer++;
            }

            currentIndex++;
        }

        while (leftPointer < leftSize) {
            numbers[currentIndex] = leftArray[leftPointer];
            leftPointer++;
            currentIndex++;
        }

        while (rightPointer < rightSize) {
            numbers[currentIndex] = rightArray[rightPointer];
            rightPointer++;
            currentIndex++;
        }
    }

    public static void printArray(int[] numbers) {

        for (int value : numbers) {
            System.out.print(value + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int[] numbers = {12, 11, 13, 5, 6, 7};

        System.out.println("Before:");
        printArray(numbers);

        mergeSort(numbers, 0, numbers.length - 1);

        System.out.println("Sorted:");
        printArray(numbers);
    }
}