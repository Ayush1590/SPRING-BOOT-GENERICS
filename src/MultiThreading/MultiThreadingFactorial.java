package MultiThreading;

public class MultiThreadingFactorial implements Runnable {
    private int n;
    public MultiThreadingFactorial(int n) {
        this.n=n;
    }
    @Override
    public void run() {
        getFactorial();
    }

    public void getFactorial() {
            int result = 1;
            int i;
            for (i = 1; i <= this.n; i++) {
                result *= i;
            }
            System.out.println("Factorial of the given num " + n + " is " + result + " and Thread is " + Thread.currentThread().getName());
        }
}
