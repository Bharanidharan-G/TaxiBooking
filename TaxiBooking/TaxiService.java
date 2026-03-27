import java.util.*;

public class TaxiService {
    Scanner sc = new Scanner(System.in);

    List<Taxi> taxis=new ArrayList<>();
    public TaxiService(int n) {
        for(int i=1;i<=n;i++){
            taxis.add(new Taxi(i));
        }
    }

    public void bookTaxi(){
        System.out.print("Enter Customer Id: ");
        int customerId = sc.nextInt();
        System.out.print("Enter Pickup Location: ");
        char from = sc.next().charAt(0);
        System.out.print("Enter Drop Location: ");
        char to = sc.next().charAt(0);
        System.out.print("Enter Pickup Time: ");
        int pickupTime = sc.nextInt();
        Taxi allocatedTaxi=null;
        int minDistance=Integer.MAX_VALUE;
        for(Taxi t:taxis){
            int distance=Math.abs(t.getCurrentLocation() - from);
            if(t.getFreeTime()<=pickupTime){
                allocatedTaxi=t;
                if(distance<minDistance){
                    allocatedTaxi=t;
                    minDistance=distance;
                }
                else if(distance==minDistance){
                    if(t.getTotalEarnings()<allocatedTaxi.getTotalEarnings()){
                        allocatedTaxi=t;
                    }
                }
            }
        }
        if(allocatedTaxi==null){
            System.out.println("Booking failed. No taxi available.");
            return;
        }

        int distance=Math.abs(from-to)*15;
        int amount=100+(distance-5)*10;
        int travelTime=Math.abs(from-to);
        int dropTime=pickupTime+travelTime;
        Booking booking=new Booking(customerId,from,to,pickupTime,dropTime,amount);
        allocatedTaxi.bookings.add(booking);
        allocatedTaxi.setFreeTime(dropTime);
        allocatedTaxi.setTotalEarnings(allocatedTaxi.getTotalEarnings()+amount);
        System.out.println("Booking successful. Allocated Taxi ID: "+allocatedTaxi.getTaxiId());
        // Logic to find the nearest available taxi and calculate fare
    }

    public void displayTaxiDetails(){
        for(Taxi t:taxis){
            System.out.println("Taxi ID: "+t.getTaxiId()+"               Total Earnings: "+t.getTotalEarnings());
            if(t.bookings.size()==0){
                System.out.println("No bookings for this taxi.");
                System.out.println();
                continue;
            }
            System.out.println("Booking ID    |     Customer ID     |    From   |      To    |     Pickup Time    |      Drop Time    |    Amount");
            for(Booking b:t.bookings){
                System.out.println(b.getBookingId()+"                 "+b.getCustomerId()+"                 "+b.getFrom()+"                 "+b.getTo()+"                 "+b.getPickupTime()+"                 "+b.getDropTime()+"                 "+b.getAmount());
            }
            System.out.println();
        }
    }
    public void viewTaxiDetailsBytaxiId(){
        System.out.print("Enter Taxi ID: ");
        int taxiId = sc.nextInt();
        for(Taxi t:taxis){
            if(t.getTaxiId()==taxiId){
                System.out.println("Taxi ID: "+t.getTaxiId()+"               Total Earnings: "+t.getTotalEarnings());
                if(t.bookings.size()==0){
                    System.out.println("No bookings for this taxi.");
                    System.out.println();
                    return;
                }
                System.out.println("Booking ID    |     Customer ID     |    From   |      To    |     Pickup Time    |      Drop Time    |    Amount");
                for(Booking b:t.bookings){
                    System.out.println(b.getBookingId()+"                 "+b.getCustomerId()+"                 "+b.getFrom()+"                 "+b.getTo()+"                 "+b.getPickupTime()+"                 "+b.getDropTime()+"                 "+b.getAmount());
                }
                System.out.println();
                return;
            }
        }
        System.out.println("Invalid Taxi ID.");
    }


}
