package MultiThreading;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
//here we are creating the amount of threads we want as we can see in op as 10 threads with main
public class MultiThreadingFactorialMain {
    public static void main(String[] args) throws InterruptedException {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        long start=System.currentTimeMillis();
        // To calculate timme diff as main thread will always finish first in multi threading or in uncalculable way
        //we use join method
        List<Thread> threadList = new ArrayList<>();
        for(int i=0;i<list.size();i++){
            MultiThreadingFactorial mf = new MultiThreadingFactorial(list.get(i));///runnable object
            Thread thread = new Thread(mf);
            thread.start();
//            thread.join();
//            Start Thread 1.
//            Wait for Thread 1 to finish (join)
//                    Start Thread 2.
//            Wait for Thread 2 to finish.
            threadList.add(thread);
        }
        threadList.stream().forEach(thread -> { //the "Total Time" will be roughly equal to the single longest-running thread, not the sum of all of them. This is the correct way to measure the execution time of a multithreaded process.
            try {
                thread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        long endtime=System.currentTimeMillis();
        System.out.println("Total Time "+(endtime-start));
        System.out.println("Main");
    }
}
 //list.stream().forEach(item-> {
//            MultiThreadingFactorial mf=new MultiThreadingFactorial(item);
//            Thread thread=new Thread(mf);
////            thread.run(); this is in sorted order of items as they are executed and wait for each thread to start and finish
//            thread.start();//runs multiple threads simoultanseously so not sorted
//        });