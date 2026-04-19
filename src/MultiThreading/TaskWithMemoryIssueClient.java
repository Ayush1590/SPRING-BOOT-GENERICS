package MultiThreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TaskWithMemoryIssueClient {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        TaskWithMemoryConsistency issue1= new TaskWithMemoryConsistency("w");
        TaskWithMemoryConsistency issue2= new TaskWithMemoryConsistency("r");
        executor.submit(issue1);
        executor.submit(issue2);
        executor.shutdown();
    }
}
