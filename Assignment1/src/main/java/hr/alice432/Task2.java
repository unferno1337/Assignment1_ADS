package hr.alice432;

public class Task2 {

    private static int calls;

    static int largest(int[] a, int i) {
        calls++;
        if (i == a.length - 1) {
            return a[i];
        }
        int rest = largest(a, i + 1);
        return a[i] >= rest ? a[i] : rest;
    }

    static void run() {
        System.out.println("Task 2 - maximum of an array");
        System.out.print("how many numbers? ");
        int n = Main.readInt();
        if (n < 1) {
            System.out.println("The array needs at least one element.");
            return;
        }

        int[] a = new int[n];
        System.out.println("enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            a[i] = Main.readInt();
        }

        calls = 0;
        int max = largest(a, 0);
        System.out.println("max = " + max + "   (calls: " + calls + ")");
    }
}
