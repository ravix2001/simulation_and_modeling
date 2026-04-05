import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

class Sim{ 

    public static double Clock, MeanInterArrivalTime, MeanServiceTime, SIGMA, 
                        LastEventTime, TotalBusy, MaxQueueLength, SumResponseTime;

    public static long NumberOfCustomers, QueueLength, NumberInService, 
                        TotalCustomers, NumberOfDepartures, LongService;

    public final static int arrival = 1;
    public final static int departure = 2;

    public static EventList FutureEventList;
    public static Queue<Customer> Customers;
    public static Random stream;

    public static void main(String[] args) {

        MeanInterArrivalTime = 4.5;
        MeanServiceTime = 3.2;
        SIGMA = 0.6;
        TotalCustomers = 1000;
        long seed = 1000;

        stream = new Random(seed);

        FutureEventList = new EventList();

        Customers = new LinkedList<>();

        Initialization();

        while(NumberOfDepartures<TotalCustomers){
            Event event = (Event) FutureEventList.getMin();

            FutureEventList.dequeue();

            Clock = event.get_time();

            if(event.get_type() == arrival){
                ProcessArrival(event);
            }
            else{
                ProcessDeparture(event);
            }
        }

        ReportGeneration();
    
    }

    public static void Initialization() {

    Clock = 0.0;
    LastEventTime = 0.0;

    QueueLength = 0;
    NumberInService = 0;
    NumberOfDepartures = 0;

    TotalBusy = 0.0;
    MaxQueueLength = 0;
    SumResponseTime = 0.0;

    // Schedule first arrival
    double firstArrival = Clock + exponential(MeanInterArrivalTime);
    FutureEventList.enqueue(new Event(firstArrival, arrival));
}

public static void ProcessArrival(Event evt) {

    // Schedule next arrival
    double nextArrival = Clock + exponential(MeanInterArrivalTime);
    FutureEventList.enqueue(new Event(nextArrival, arrival));

    Customer customer = new Customer(Clock);

    if (NumberInService == 0) {
        // Server idle → start service
        NumberInService = 1;

        double serviceTime = exponential(MeanServiceTime);
        TotalBusy += serviceTime;

        FutureEventList.enqueue(
            new Event(Clock + serviceTime, departure)
        );
    } else {
        // Server busy → join queue
        Customers.add(customer);
        QueueLength++;

        if (QueueLength > MaxQueueLength)
            MaxQueueLength = QueueLength;
    }
}

public static void ProcessDeparture(Event evt) {

    NumberOfDepartures++;

    if (!Customers.isEmpty()) {

        // Take next customer from queue
        Customer customer = (Customer) Customers.remove();
        QueueLength--;

        double responseTime = Clock - customer.arrivalTime;
        SumResponseTime += responseTime;

        double serviceTime = exponential(MeanServiceTime);
        TotalBusy += serviceTime;

        FutureEventList.enqueue(
            new Event(Clock + serviceTime, departure)
        );

    } else {
        // Queue empty → server idle
        NumberInService = 0;
    }
}

public static void ReportGeneration() {

    System.out.println("------ Simulation Results ------");
    System.out.println("Total customers served: " + NumberOfDepartures);
    System.out.println("Average response time: " +
            (SumResponseTime / NumberOfDepartures));
    System.out.println("Maximum queue length: " + MaxQueueLength);
    System.out.println("Server utilization: " +
            (TotalBusy / Clock));
}

public static double exponential(double mean) {
    return -mean * Math.log(1 - stream.nextDouble());
}

}