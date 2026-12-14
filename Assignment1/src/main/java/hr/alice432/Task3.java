package hr.alice432;

public class Task3 {

    private static int calls;
    private static int lastCalls;

    static long powModLinear(long a, long n, long m) {
        calls++;
        if (n == 0) {
            return 1 % m;
        }
        return mod(a * powModLinear(a, n - 1, m), m);
    }

    static long powModFast(long a, long n, long m) {
        calls++;
        if (n == 0) {
            return 1 % m;
        }
        long half = powModFast(a, n / 2, m);
        long square = mod(half * half, m);
        if (n % 2 == 1) {
            square = mod(square * a, m);
        }
        return square;
    }

    private static long mod(long value, long m) {
        long rest = value % m;
        return rest < 0 ? rest + m : rest;
    }

    private static long measureLinear(long a, long n, long m) {
        calls = 0;
        long result = powModLinear(a, n, m);
        lastCalls = calls;
        return result;
    }

    private static long measureFast(long a, long n, long m) {
        calls = 0;
        long result = powModFast(a, n, m);
        lastCalls = calls;
        return result;
    }

    static void run() {
        System.out.println("Task 3 - a^n mod m, two recursive versions");
        System.out.print("a = ");
        long a = Main.readLong();
        System.out.print("n = ");
        long n = Main.readLong();
        System.out.print("m = ");
        long m = Main.readLong();

        if (m < 1) {
            System.out.println("m must be at least 1.");
            return;
        }
        if (n < 0) {
            System.out.println("n must not be negative.");
            return;
        }
        if (m > 3037000499L) {
            System.out.println("m is too large, a * a would overflow a long before the modulo.");
            return;
        }

        a = mod(a, m);

        long first = measureLinear(a, n, m);
        int linearCalls = lastCalls;
        long second = measureFast(a, n, m);
        int fastCalls = lastCalls;

        System.out.println("a^n mod m with a * a^(n-1)      = " + first + "   (calls: " + linearCalls + ")");
        System.out.println("a^n mod m with (a^(n/2))^2      = " + second + "   (calls: " + fastCalls + ")");

        System.out.println();
        long forX = measureFast(3, Main.X, 1000);
        System.out.println("3^x mod 1000 = 3^" + Main.X + " mod 1000 = " + forX
                + "   (calls: " + lastCalls + ")");

        System.out.println();
        System.out.println("calls measured for a = 3, m = 1000:");
        System.out.println("        n   a*a^(n-1)   (a^(n/2))^2");
        int[] sizes = {10, 100, 1000};
        for (int i = 0; i < sizes.length; i++) {
            measureLinear(3, sizes[i], 1000);
            int linear = lastCalls;
            measureFast(3, sizes[i], 1000);
            int fast = lastCalls;
            System.out.printf("%9d %11d %13d%n", sizes[i], linear, fast);
        }

        System.out.println();
        System.out.println("first version with n = 1 000 000:");
        try {
            measureLinear(3, 1000000, 1000);
            System.out.println("finished, calls: " + lastCalls);
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError - the recursion needs 1 000 000 nested calls,");
            System.out.println("and the stack of the JVM is only a few thousand calls deep.");
        }
    }
}
