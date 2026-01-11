public class Array {
    public class SumOfArray {
    static int sumOfArrays(int[] array, int index) {
        if (index == array.length)
            return 0;
        return array[index] + sumOfArrays(array, index + 1);
    }

    public static void main(String[] args) {
        int[] data = {9, 2, 3, 4, 5};
        System.out.println("Sum of Arrays:");
        System.out.println(sumOfArrays(data, 0));
    }
}
}
