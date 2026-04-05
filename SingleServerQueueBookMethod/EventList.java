import java.util.PriorityQueue;

class EventList {

    private PriorityQueue<Event> list;

    public EventList() {
        list = new PriorityQueue<>(
            (e1, e2) -> Double.compare(e1.get_time(), e2.get_time())
        );
    }

    public void enqueue(Event e) {
        list.add(e);
    }

    public void dequeue() {
        list.poll();
    }

    public Event getMin() {
        return list.peek();
    }
}
