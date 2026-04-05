import java.util.Random;

public class SingleServerQueueSimulation {

    static Random random = new Random();

    // Generate exponential random variable
    static double exponential(double rate) {
        return -Math.log(1 - random.nextDouble()) / rate;
    }

    public static void main(String[] args) {

        int NUM_CUSTOMERS = 1000;
        double arrivalRate = 2.0;   // λ
        double serviceRate = 3.0;   // μ

        double currentTime = 0.0;
        double serverFreeTime = 0.0;

        double totalWaitingTime = 0.0;
        double totalTurnaroundTime = 0.0;
        double totalServiceTime = 0.0;

        for (int i = 1; i <= NUM_CUSTOMERS; i++) {

            double interArrivalTime = exponential(arrivalRate);
            currentTime += interArrivalTime;

            double serviceTime = exponential(serviceRate);
            totalServiceTime += serviceTime;

            double serviceStartTime = Math.max(currentTime, serverFreeTime);
            double waitingTime = serviceStartTime - currentTime;
            double departureTime = serviceStartTime + serviceTime;

            totalWaitingTime += waitingTime;
            totalTurnaroundTime += (departureTime - currentTime);

            serverFreeTime = departureTime;
        }

        double avgWaitingTime = totalWaitingTime / NUM_CUSTOMERS;
        double avgTurnaroundTime = totalTurnaroundTime / NUM_CUSTOMERS;
        double serverUtilization = totalServiceTime / serverFreeTime;

        System.out.println("----- Single Server Queue Simulation -----");
        System.out.println("Customers simulated: " + NUM_CUSTOMERS);
        System.out.printf("Average Waiting Time: %.4f%n", avgWaitingTime);
        System.out.printf("Average Turnaround Time: %.4f%n", avgTurnaroundTime);
        System.out.printf("Server Utilization: %.4f%n", serverUtilization);
    }
}