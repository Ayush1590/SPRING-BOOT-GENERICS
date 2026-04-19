package MultiThreading;

import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;

public class FlightTaskCallable implements Callable<List<FlightData>> {
    private String src;
    private String des;
    private Date jdate;
    private FlightService flightServices;

    public FlightTaskCallable(String src, String des, Date jdate, FlightService flightServices) {
            this.src = src;
            this.des = des;
            this.jdate = jdate;
            this.flightServices = flightServices;
    }
    @Override
    public List<FlightData> call() throws Exception {
        return flightServices.getFlights(src,des,jdate);
    }
}
