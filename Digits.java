public class Digits {
    static int countOfDigits(int number) {
        if (number == 0)
            return 0;
        return 1 + countOfDigits(number / 10);
    }

    public static void main(String[] args) {
        System.out.println("Count of Digits:");
        System.out.println(countOfDigits(12345));
    }
}

