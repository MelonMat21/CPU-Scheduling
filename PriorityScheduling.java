import java.util.ArrayList;

public class PriorityScheduling extends NonPreemptiveScheduler {

    public PriorityScheduling() {
        super("Priority (Non-Preemptive)");
    }

    Process pick(ArrayList<Process> ready) {
        Process best = ready.get(0);
        for (Process p : ready) {
            if (p.pri < best.pri || (p.pri == best.pri && p.at < best.at)) best = p;
        }
        return best;
    }
}