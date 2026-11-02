public class TimesTableArray {
    public static void main(String[] args) {
        int size = 12;
        int number = 5;
        int[] timesTable = getTimesTable(size, number);
        printArray(timesTable);
    }

    private static int[] getTimesTable(int requiredSize, int requiredNumber) {
        int[] table = new int[requiredSize];

        for (int i = 0; i < requiredSize; i++) {
            table[i] = requiredNumber * (i + 1);
        }

        return table;
    }

    private static void printArray(int[] integerArray) {
        for (int value : integerArray) {
            System.out.println(value);
        }
    }
} 

