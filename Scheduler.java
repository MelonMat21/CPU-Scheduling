import java.util.ArrayList;

public abstract class Scheduler {
    String name;
    ArrayList<String> labels = new ArrayList<>();   
    ArrayList<Integer> times = new ArrayList<>();   

    public Scheduler(String name) {
        this.name = name;
    }

    public abstract void run(ArrayList<Process> list);

    void reset(ArrayList<Process> list) {
        labels.clear();
        times.clear();
        for (Process p : list) p.reset();
    }

    void addGantt(String label, int start, int end) {
        if (labels.isEmpty()) times.add(start);
        int last = labels.size() - 1;
        if (last >= 0 && labels.get(last).equals(label)) {
            times.set(times.size() - 1, end);
        } else {
            labels.add(label);
            times.add(end);
        }
    }

    void finish(Process p, int time) {
        p.ct = time;
        p.tat = p.ct - p.at;
        p.wt = p.tat - p.bt;
    }

    public void print(ArrayList<Process> list) {
        System.out.println("\n==================================================");
        System.out.println("  " + name);
        System.out.println("==================================================");

        System.out.println("\nGantt Chart:\n");
        String line = "-".repeat(8 * labels.size() + 1);
        System.out.println(line);
        System.out.print("|");
        for (String label : labels) {
            System.out.print(" " + label + "\t|");
        }
        System.out.println();
        System.out.println(line);
        for (int t : times) {
            System.out.print(t + "\t");
        }
        System.out.println("\n");

        System.out.println("PID\tAT\tBT\tPRI\tCT\tTAT\tWT\tRT");
        System.out.println("------------------------------------------------------------------");
        double totalTat = 0, totalWt = 0, totalRt = 0;
        for (Process p : list) {
            System.out.println("P" + p.pid + "\t" + p.at + "\t" + p.bt + "\t" + p.pri + "\t"
                    + p.ct + "\t" + p.tat + "\t" + p.wt + "\t" + p.rt);
            totalTat += p.tat;
            totalWt += p.wt;
            totalRt += p.rt;
        }
        System.out.println();
        System.out.printf("Average Turnaround Time:\t%.2f%n", totalTat / list.size());
        System.out.printf("Average Waiting Time:\t\t%.2f%n", totalWt / list.size());
        System.out.printf("Average Response Time:\t\t%.2f%n", totalRt / list.size());
    }
}