import java.util.Scanner;

public class StrongNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int start = scanner.nextInt();
        int end = scanner.nextInt();

        for (int i = start; i <= end; i++) {
            if (isStrongNumber(i)) {
                System.out.println(i);
            }
        }

        scanner.close();
    }

    public static boolean isStrongNumber(int num) {
        int factorialSum = 0;
        String numStr = Integer.toString(num);

        for (char digit : numStr.toCharArray()) {
            int digitInt = Character.getNumericValue(digit);
            factorialSum += factorial(digitInt);
        }

        return num == factorialSum;
    }

    public static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}