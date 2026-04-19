package MultiThreading;

public class TaskWithMemoryConsistency implements Runnable {
    private String type;
    private static volatile int data=0;
    public TaskWithMemoryConsistency(String type) {
        this.type = type;
    }
    @Override
    public void run() {
        if(!this.type.equalsIgnoreCase("w")){
            while(data!=5){
                data++;
                System.out.println("Write Data"+data);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

        }
        else{
            int temp=0;
            while(true){
                if(temp!=data){
                    System.out.println("Read data"+data);
                    temp=data;
                }
            }
        }
    }

    public static void main(String[] args) {

    }
}
