package MultiThreading;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class VistaraFlightServiceImpl implements FlightService{
    @Override
    public List<FlightData> getFlights(String src,String des, Date jdate){
        List<FlightData> list = new ArrayList<>();
        list.add(new FlightData(src,des,jdate,200,1,FlightProvider.vistara));
        list.add(new FlightData(src,des,jdate,100,2,FlightProvider.vistara));
        list.add(new FlightData(src,des,jdate,300,3,FlightProvider.vistara));
        list.add(new FlightData(src,des,jdate,400,4,FlightProvider.vistara));
        return list;
    }
}
