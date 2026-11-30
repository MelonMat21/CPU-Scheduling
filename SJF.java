import java.util.ArrayList;

public class SJF extends NonPreemptiveScheduler {

    public SJF() {
        super("SJF (Non-Preemptive)");
    }

    Process pick(ArrayList<Process> ready) {
        Process best = ready.get(0);
        for (Process p : ready) {
            if (p.bt < best.bt || (p.bt == best.bt && p.at < best.at)) best = p;
        }
        return best;
    }
}