import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Random rng = new Random();

    public static void main(String[] args) {
        System.out.println("=== CPU SCHEDULING SIMULATOR ===");
        ArrayList<Process> list = createProcesses();

        while (true) {
            System.out.println("\nChoose algorithm:");
            System.out.println(" 1 - FCFS (Non-Preemptive)");
            System.out.println(" 2 - SJF (Non-Preemptive)");
            System.out.println(" 3 - Round Robin (Preemptive)");
            System.out.println(" 4 - Priority (Non-Preemptive)");
            System.out.println(" 5 - Run ALL");
            System.out.println(" 6 - New processes");
            System.out.println(" 0 - Exit");
            int choice = readInt("Choice: ", 0, 6);

            if (choice == 0) {
                System.out.println("Bye!");
                break;
            } else if (choice == 1) {
                runAlgorithm(new FCFS(), list);
            } else if (choice == 2) {
                runAlgorithm(new SJF(), list);
            } else if (choice == 3) {
                int q = readInt("Time quantum: ", 1, 1000);
                runAlgorithm(new RoundRobin(q), list);
            } else if (choice == 4) {
                runAlgorithm(new PriorityScheduling(), list);
            } else if (choice == 5) {
                int q = readInt("Time quantum for Round Robin: ", 1, 1000);
                runAlgorithm(new FCFS(), list);
                runAlgorithm(new SJF(), list);
                runAlgorithm(new RoundRobin(q), list);
                runAlgorithm(new PriorityScheduling(), list);
            } else if (choice == 6) {
                list = createProcesses();
            }
        }
    }

    static void runAlgorithm(Scheduler s, ArrayList<Process> list) {
        s.run(list);
        s.print(list);
    }

    static ArrayList<Process> createProcesses() {
        System.out.println("\n 1 - Enter manually");
        System.out.println(" 2 - Generate random");
        int mode = readInt("Choice: ", 1, 2);
        int n = readInt("Number of processes: ", 1, 100);

        ArrayList<Process> list;
        if (mode == 1) {
            list = manualInput(n);
        } else {
            list = randomInput(n);
        }

        System.out.println("\nPID\tAT\tBT\tPRI");
        System.out.println("--------------------------------");
        for (Process p : list) {
            System.out.println("P" + p.pid + "\t" + p.at + "\t" + p.bt + "\t" + p.pri);
        }
        return list;
    }

    static ArrayList<Process> manualInput(int n) {
        ArrayList<Process> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            System.out.println("-- Process P" + i + " --");
            int at = readInt("  Arrival time: ", 0, 100000);
            int bt = readInt("  Burst time: ", 1, 100000);
            int pri = readInt("  Priority (lower number = higher priority): ", 0, 100000);
            list.add(new Process(i, at, bt, pri));
        }
        return list;
    }

    static ArrayList<Process> randomInput(int n) {
        ArrayList<Integer> priorities = new ArrayList<>();
        for (int i = 1; i <= n; i++) priorities.add(i);
        Collections.shuffle(priorities);

        ArrayList<Process> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            int at = rng.nextInt(11);
            int bt = 1 + rng.nextInt(10);
            list.add(new Process(i, at, bt, priorities.get(i - 1)));
        }
        return list;
    }

    static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v >= min && v <= max) return v;
            } catch (NumberFormatException e) {
            }
            System.out.println("  Enter a number from " + min + " to " + max + ".");
        }
    }
}