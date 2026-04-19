package MultiThreading;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class IndigoFlightServiceImpl implements FlightService {
    @Override
    public List<FlightData> getFlights(String src, String des, Date jdate){
        List<FlightData> list = new ArrayList<>();
        list.add(new FlightData(src,des,jdate,700,1,FlightProvider.indigo));
        list.add(new FlightData(src,des,jdate,400,2,FlightProvider.indigo));
        list.add(new FlightData(src,des,jdate,600,3,FlightProvider.indigo));
        list.add(new FlightData(src,des,jdate,800,4,FlightProvider.indigo));
        return list;
    }
}
