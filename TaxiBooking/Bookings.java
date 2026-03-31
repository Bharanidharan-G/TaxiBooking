class Bookings {
    int bookingId;
    int cutomerId;
    char pickupLocation;
    char dropLocation;
    int pickTime;
    int dropTime;
    int amount;
    int bkId=1;
    Bookings(int cutomerId,char pickupLocation,char dropLocation,int pickTime,int dropTime,int amount){
        this.bookingId=bkId++;
        this.cutomerId=cutomerId;
        this.pickupLocation=pickupLocation;
        this.dropLocation=dropLocation;
        this.pickTime=pickTime;
        this.dropTime=dropTime;
        this.amount=amount;
    }
}
