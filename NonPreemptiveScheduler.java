import java.util.ArrayList;

public abstract class NonPreemptiveScheduler extends Scheduler {

    public NonPreemptiveScheduler(String name) {
        super(name);
    }

    abstract Process pick(ArrayList<Process> ready);

    public void run(ArrayList<Process> list) {
        reset(list);
        ArrayList<Process> notDone = new ArrayList<>(list);
        int time = 0;

        while (!notDone.isEmpty()) {
            ArrayList<Process> ready = new ArrayList<>();
            for (Process p : notDone) {
                if (p.at <= time) ready.add(p);
            }

            if (ready.isEmpty()) {
                int next = notDone.get(0).at;
                for (Process p : notDone) {
                    if (p.at < next) next = p.at;
                }
                addGantt("IDLE", time, next);
                time = next;
                continue;
            }

            Process p = pick(ready);
            notDone.remove(p);
            p.markStart(time);
            addGantt("P" + p.pid, time, time + p.bt);
            time += p.bt;
            finish(p, time);
        }
    }
}