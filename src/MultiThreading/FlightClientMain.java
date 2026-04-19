package MultiThreading;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

public class FlightClientMain {
    public static void main(String[] args) {
        List<FlightService> flightServices = new ArrayList<>();
        FlightService service1=new IndigoFlightServiceImpl();
        FlightService service2=new VistaraFlightServiceImpl();
        flightServices.add(service1);
        flightServices.add(service2);
        ExecutorService executorService = Executors.newFixedThreadPool(flightServices.size());
        List<Future<List<FlightData>>> result=flightServices.stream().map(s->{
            FlightTaskCallable task=new FlightTaskCallable("delhi","mumbai",new Date(),s);
            return executorService.submit(task);
        }).toList();

        result.stream().forEach(f->{
            try {
                System.out.println(f.get());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
