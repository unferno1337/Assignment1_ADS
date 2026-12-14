package hr.alice432;

public class Task1 {

    private static int calls;

    static int sumDigits(long n, int b) {
        calls++;
        if (n == 0) {
            return 0;
        }
        return (int) Math.abs(n % b) + sumDigits(n / b, b);
    }

    static void run() {
        System.out.println("Task 1 - sum of the digits of n written in base b");
        System.out.print("n = ");
        long n = Main.readLong();
        System.out.print("b = ");
        int b = Main.readInt();

        if (b < 2) {
            System.out.println("The base must be at least 2.");
            return;
        }

        calls = 0;
        int sum = sumDigits(n, b);
        System.out.println("the digits of " + n + " in base " + b + " add up to " + sum
                + "   (calls: " + calls + ")");

        System.out.println();
        System.out.println("for x = " + Main.X + ":");
        calls = 0;
        int base10 = sumDigits(Main.X, 10);
        int base10Calls = calls;
        calls = 0;
        int base2 = sumDigits(Main.X, 2);
        int base2Calls = calls;
        System.out.println("  base 10 -> " + base10 + "   (calls: " + base10Calls + ")");
        System.out.println("  base 2  -> " + base2 + "   (calls: " + base2Calls + ")");
    }
}
