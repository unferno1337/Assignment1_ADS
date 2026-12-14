package hr.alice432;

public class Task4 {

    private static int calls;
    private static int lastCalls;

    static long g(long p, long q, int n) {
        calls++;
        if (n == 0) {
            return p;
        }
        if (n == 1) {
            return q;
        }
        return g(p, q, n - 1) + g(p, q, n - 2);
    }

    private static long measure(long p, long q, int n) {
        calls = 0;
        long value = g(p, q, n);
        lastCalls = calls;
        return value;
    }

    static void run() {
        System.out.println("Task 4 - G(0) = p, G(1) = q, G(n) = G(n-1) + G(n-2)");
        System.out.print("p = ");
        long p = Main.readLong();
        System.out.print("q = ");
        long q = Main.readLong();
        System.out.print("n = ");
        int n = Main.readInt();

        if (n < 0) {
            System.out.println("n must not be negative.");
            return;
        }
        if (n > 40) {
            System.out.println("n is too big for this version. Nothing is remembered, so the");
            System.out.println("same values are calculated again and again, and the number of");
            System.out.println("calls grows exponentially - n = 40 already means billions.");
            return;
        }

        long value = measure(p, q, n);
        System.out.println("G(" + n + ") = " + value + "   (calls: " + lastCalls + ")");

        System.out.println();
        System.out.println("G(20) for p = 0, q = 1  -> " + measure(0, 1, 20) + "   (calls: " + lastCalls + ")");
        System.out.println("G(20) for p = 2, q = 5  -> " + measure(2, 5, 20) + "   (calls: " + lastCalls + ")");

        System.out.println();
        System.out.println("calls measured, the number does not depend on p and q:");
        printCalls(5);
        printCalls(10);
        printCalls(15);
        printCalls(20);
    }

    private static void printCalls(int n) {
        measure(0, 1, n);
        System.out.println("  n = " + n + "  ->  " + lastCalls + " calls");
    }
}
