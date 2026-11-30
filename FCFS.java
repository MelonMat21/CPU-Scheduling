import java.util.ArrayList;

public class FCFS extends NonPreemptiveScheduler {

    public FCFS() {
        super("FCFS (Non-Preemptive)");
    }

    Process pick(ArrayList<Process> ready) {
        Process best = ready.get(0);
        for (Process p : ready) {
            if (p.at < best.at) best = p;
        }
        return best;
    }
}