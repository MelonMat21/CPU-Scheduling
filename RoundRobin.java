import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class RoundRobin extends Scheduler {
    int quantum;

    public RoundRobin(int quantum) {
        super("Round Robin (Preemptive, q=" + quantum + ")");
        this.quantum = quantum;
    }

    public void run(ArrayList<Process> list) {
        reset(list);

        ArrayList<Process> notArrived = new ArrayList<>(list);
        notArrived.sort((a, b) -> a.at - b.at);   
        Queue<Process> queue = new LinkedList<>();
        int time = 0;

        addArrivals(notArrived, queue, time);

        while (!queue.isEmpty() || !notArrived.isEmpty()) {

            if (queue.isEmpty()) {
                int next = notArrived.get(0).at;
                addGantt("IDLE", time, next);
                time = next;
                addArrivals(notArrived, queue, time);
                continue;
            }

            Process p = queue.poll();
            p.markStart(time);
            int slice = Math.min(quantum, p.remaining);
            addGantt("P" + p.pid, time, time + slice);
            time += slice;
            p.remaining -= slice;

            addArrivals(notArrived, queue, time);

            if (p.remaining == 0) {
                finish(p, time);
            } else {
                queue.add(p);
            }
        }
    }

    void addArrivals(ArrayList<Process> notArrived, Queue<Process> queue, int time) {
        while (!notArrived.isEmpty() && notArrived.get(0).at <= time) {
            queue.add(notArrived.remove(0));
        }
    }
}