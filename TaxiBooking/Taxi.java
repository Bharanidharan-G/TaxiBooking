import java.util.*;

class Taxi{
    private int taxiId;
    private char currentLocation='A';
    private int totalEarnings=0;
    private int freeTime=0;
    

    List<Booking> bookings=new ArrayList<>();

    public Taxi(int taxiId){
        this.taxiId=taxiId;
    }

    public int getTaxiId(){
        return taxiId;
    }

    public int getTotalEarnings(){
        return totalEarnings;
    }

    public int getFreeTime(){
        return freeTime;
    }

    public void setTotalEarnings(int totalEarnings){
        this.totalEarnings=totalEarnings;
    }

    public void setFreeTime(int freeTime){
        this.freeTime=freeTime;
    }

    public char getCurrentLocation(){
        return currentLocation;
    }

}