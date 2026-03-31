import java.util.*;

class Taxiservice {
    Scanner sc=new Scanner(System.in);
    List<Taxi> taxi=new ArrayList<>();
    Taxiservice(int n){
        for(int i=1;i<=n;i++){
            taxi.add(new Taxi(i));
        }
    }
    void bookTaxi(){
        System.out.print("Enter Customer Id:");
        int cId=sc.nextInt();
        System.out.print("Enter Pickup Location:");
        char from=sc.next().charAt(0);
        System.out.print("Enter Drop Location:");
        char to=sc.next().charAt(0);
        System.out.println("Enter Pickup Time:");
        int pTime=sc.nextInt();
        Taxi t=null;
        int mindis=Integer.MAX_VALUE;
        for(Taxi tx:taxi){
            int distance=Math.abs(tx.currentLocation-from);
            if(tx.freeTime <= pTime){
                if(distance < mindis){
                    mindis=distance;
                    t=tx;
                }
                else if(distance==mindis){
                    if(tx.totalEarnings < t.totalEarnings){
                        t=tx;
                    }
                }
            }
        }
        if(t==null){
            System.out.println("Booking Rejected. Taxi not avilable!");
            return;
        }
        int distance=Math.abs(from-to)*10;
        int amount=100+(distance-5)*10;
        int travlTime=Math.abs(from-to);
        int dropTime=pTime+travlTime;
        t.freeTime=dropTime;
        t.totalEarnings+=amount;
        t.currentLocation=to;
        Bookings b=new Bookings(cId,from,to,pTime,dropTime,amount);
        t.booking.add(b);
        System.out.println("Booking Confirmed! Taxi Id:"+t.taxiId);
    }

    void viewTaxiDetails(){
        for(Taxi t:taxi){
            if(t.booking.size()==0){
                continue;
            }
            System.out.println("Taxi Id: "+t.taxiId);
            System.out.println("Total Earnings: "+t.totalEarnings);
            System.out.println("Booking ID   Coustomer ID     from            to         pickup Time      drop Time       Amount");
            for(Bookings b:t.booking){
                System.out.println(b.bookingId+"              "+b.cutomerId+"              "+b.pickupLocation+"              "+b.dropLocation+"              "+b.pickTime+"              "+b.dropTime+"              "+b.amount);
            }
            System.out.println();
        }
    }

}
