class Event {
    private double time;
    private int type;

    public Event(double time, int type) {
        this.time = time;
        this.type = type;
    }

    public double get_time() {
        return time;
    }

    public int get_type() {
        return type;
    }
}
