package MultiThreading;

import java.util.Date;

public class FlightData {
    private String src;
    private String dest;
    private Date jdate;
    private int cost;

    @Override
    public String toString() {
        return "FlightData{" +
                "src='" + src + '\'' +
                ", dest='" + dest + '\'' +
                ", jdate=" + jdate +
                ", cost=" + cost +
                ", id=" + id +
                ", provider=" + provider +
                '}';
    }

    public String getSrc() {
        return src;
    }

    public void setSrc(String src) {
        this.src = src;
    }

    public String getDest() {
        return dest;
    }

    public void setDest(String dest) {
        this.dest = dest;
    }

    public Date getJdate() {
        return jdate;
    }

    public void setJdate(Date jdate) {
        this.jdate = jdate;
    }

    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public FlightProvider getProvider() {
        return provider;
    }

    public void setProvider(FlightProvider provider) {
        this.provider = provider;
    }

    public FlightData(String src, String dest, Date jdate, int cost, int id, FlightProvider provider) {
        this.src = src;
        this.dest = dest;
        this.jdate = jdate;
        this.cost = cost;
        this.id = id;
        this.provider = provider;
    }

    private int id;
    private FlightProvider provider;
}
