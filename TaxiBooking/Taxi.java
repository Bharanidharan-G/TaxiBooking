import java.util.*;

class Taxi {
    int taxiId;
    char currentLocation = 'A';
    int freeTime=0;
    int totalEarnings=0;

        Taxi(int taxiId){
            this.taxiId=taxiId;
        }
        List<Bookings> booking=new ArrayList<>();

}
