package MultiThreading;

import java.util.concurrent.Callable;

public class TaskWithCallable implements Callable {
    @Override
    public String call() throws Exception {
        return "I am in callable";
    }
}
