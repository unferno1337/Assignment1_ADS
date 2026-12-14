package hr.alice432;

public class Task6 {

    private static int calls;
    private static int moves;
    private static int[] diskMoves;
    private static boolean showMoves;

    static void hanoi(int n, char from, char to, char via) {
        calls++;
        if (n == 0) {
            return;
        }
        hanoi(n - 1, from, via, to);
        moves++;
        diskMoves[n]++;
        if (showMoves) {
            System.out.println("disk " + n + ": " + from + " -> " + to);
        }
        hanoi(n - 1, via, to, from);
    }

    private static void start(int n, boolean print) {
        calls = 0;
        moves = 0;
        showMoves = print;
        diskMoves = new int[n + 1];
    }

    static void run() {
        System.out.println("Task 6 - Tower of Hanoi");
        System.out.print("how many disks? ");
        int n = Main.readInt();
        if (n < 1) {
            System.out.println("There has to be at least one disk.");
            return;
        }

        start(n, true);
        hanoi(n, 'A', 'C', 'B');
        System.out.println();
        System.out.println("moves for n = " + n + ": " + moves);

        System.out.println();
        System.out.println("number of moves:");
        for (int k = 1; k <= 6; k++) {
            start(k, false);
            hanoi(k, 'A', 'C', 'B');
            System.out.println("  n = " + k + "  ->  " + moves + (moves == 1 ? " move" : " moves"));
        }

        int big = 10;
        start(big, false);
        hanoi(big, 'A', 'C', 'B');
        System.out.println();
        System.out.println("how often each disk moves for n = " + big + ":");
        for (int k = 1; k <= big; k++) {
            System.out.println("  disk " + k + "  ->  " + diskMoves[k] + " times");
        }
        System.out.println("  disk 3 moves " + diskMoves[3] + " times, and 2^(n-3) = 2^"
                + (big - 3) + " = " + (1 << (big - 3)));
    }
}
