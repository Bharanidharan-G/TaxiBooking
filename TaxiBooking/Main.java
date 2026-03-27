import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaxiService taxiService = new TaxiService(4);
        boolean f=true;
        while(f){
            System.out.println("1.Book Taxi");
            System.out.println("2.Display Taxi Details");
            System.out.println("3.View Taxi Details by Taxi ID");
            System.out.println("4.Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    taxiService.bookTaxi();
                    break;
                case 2:
                    taxiService.displayTaxiDetails();
                    break;
                case 3:
                    taxiService.viewTaxiDetailsBytaxiId();
                    break;
                case 4:
                    f=false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        sc.close();
    }
}
