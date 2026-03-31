import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		boolean f=true;
        Taxiservice taxiservice=new Taxiservice(4);
        while(f){
            System.out.println("1.Book Taxi\n2.View Taxi Details\n3.Exit");
            int ch=sc.nextInt();
            switch(ch){
                case 1:
                    taxiservice.bookTaxi();
                    break;
                case 2:
                    taxiservice.viewTaxiDetails();
                    break;
                case 3:
                    f=false;
                    break;
                default:
                    System.out.println("Invalid Choice"); 
            }
        }
        sc.close();
	}
}