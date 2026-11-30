public class Process {
    int pid, at, bt, pri;          
    int remaining, start;          
    int ct, tat, wt, rt;          

    public Process(int pid, int at, int bt, int pri) {
        this.pid = pid;
        this.at = at;
        this.bt = bt;
        this.pri = pri;
        reset();
    }

    public void reset() {
        remaining = bt;
        start = -1;
        ct = tat = wt = rt = 0;
    }

    public void markStart(int time) {
        if (start == -1) {
            start = time;
            rt = time - at;
        }
    }
}