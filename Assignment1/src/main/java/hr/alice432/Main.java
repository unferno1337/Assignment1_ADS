package hr.alice432;

import java.util.Scanner;

public class Main {

    static final int X = 109;
    static final int V = 9;

    private static final Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Algorithms and Data Structures - Assignment 1: Recursion");
        System.out.println("ID 260109    x = " + X + "    v = " + V);
        System.out.println();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt();
            System.out.println();

            switch (choice) {
                case 1:
                    Task1.run();
                    break;
                case 2:
                    Task2.run();
                    break;
                case 3:
                    Task3.run();
                    break;
                case 4:
                    Task4.run();
                    break;
                case 5:
                    Task5.run();
                    break;
                case 6:
                    Task6.run();
                    break;
                case 7:
                    Task7.run();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Unknown option, choose a number from 0 to 7.");
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("1 - sum of the digits of n in base b");
        System.out.println("2 - maximum of an array");
        System.out.println("3 - a^n mod m, two recursive versions");
        System.out.println("4 - G(n) = G(n-1) + G(n-2)");
        System.out.println("5 - Task 5 (written on paper)");
        System.out.println("6 - Tower of Hanoi");
        System.out.println("7 - strings over {a, b} without \"bb\"");
        System.out.println("0 - quit");
        System.out.print("> ");
    }

    static int readInt() {
        while (true) {
            long value = readLong();
            if (value >= Integer.MIN_VALUE && value <= Integer.MAX_VALUE) {
                return (int) value;
            }
            System.out.println("That number does not fit into an int, try again:");
        }
    }

    static long readLong() {
        while (true) {
            if (!keyboard.hasNext()) {
                System.out.println();
                System.out.println("Input ended.");
                System.exit(0);
            }
            String token = keyboard.next();
            try {
                return Long.parseLong(token);
            } catch (NumberFormatException e) {
                System.out.println("\"" + token + "\" is not an integer, try again:");
            }
        }
    }
}
