package MultiThreading;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
//Here we are using multithreading but the number of threads is not in our controll but the process
//Since it's the main method total number of threads =number of core+1
public class Factorial {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        Long starttime=System.currentTimeMillis();
        //list.stream().map(item -> getFactorial(item)).forEach(item -> System.out.println("Factorial of the given num is "+item+" and Thread is "+Thread.currentThread().getName()));
        //Parallel processing multi threading
        list.parallelStream().map(item -> getFactorial(item)).forEach(item -> System.out.println("Factorial of the given num is "+item+" and Thread is "+Thread.currentThread().getName()));
        long endtime=System.currentTimeMillis();
        System.out.println("Total Time "+(endtime-starttime));

    }
    public static int getFactorial(int n){
        if(n==0 || n==1){
            return 1;

        }
        return getFactorial(n-1)*n;
    }
}
