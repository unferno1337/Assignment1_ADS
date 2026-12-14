package hr.alice432;

public class Task7 {

    private static int calls;
    private static int found;
    private static boolean showStrings;
    private static int lastCalls;
    private static int lastFound;

    static void gen(String prefix, int n) {
        calls++;
        if (prefix.length() == n) {
            found++;
            if (showStrings) {
                String shown = prefix.isEmpty() ? "(empty string)" : prefix;
                System.out.print((found == 1 ? "" : " ") + shown);
            }
            return;
        }
        gen(prefix + "a", n);
        if (!prefix.endsWith("b")) {
            gen(prefix + "b", n);
        }
    }

    private static void count(int n) {
        calls = 0;
        found = 0;
        showStrings = false;
        gen("", n);
        lastCalls = calls;
        lastFound = found;
    }

    static void run() {
        System.out.println("Task 7 - strings of length n over {a, b} without \"bb\"  (v = 9)");
        System.out.print("n = ");
        int n = Main.readInt();
        if (n < 0) {
            System.out.println("n must not be negative.");
            return;
        }

        calls = 0;
        found = 0;
        showStrings = true;
        gen("", n);
        System.out.println();
        System.out.println(found + " strings   (calls: " + calls + ")");

        System.out.println();
        System.out.println("growth of the work:");
        System.out.println("     n    strings      calls");
        int[] sizes = {5, 10, 15};
        for (int i = 0; i < sizes.length; i++) {
            count(sizes[i]);
            System.out.printf("%6d %10d %10d%n", sizes[i], lastFound, lastCalls);
        }
    }
}
