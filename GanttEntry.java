public class GanttEntry {
    private final String label; 
    private final int start;
    private int end;

    public GanttEntry(String label, int start, int end) {
        this.label = label;
        this.start = start;
        this.end = end;
    }

    public String getLabel() { return label; }
    public int getStart()    { return start; }
    public int getEnd()      { return end; }
    public void setEnd(int end) { this.end = end; }
}
