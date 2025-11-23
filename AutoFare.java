import java.util.Scanner;
public class AutoFare
{
    public static void main(String[] args){
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter the distance (in km):");
    double distance = sc.nextDouble();
    System.out.println("Enter the time (in minutes):");
    double time = sc.nextInt();
    System.out.println("Is this customer local?(yes/no):");
    String isLocalInput = sc.next();
    boolean isLocal=isLocalInput.equalsIgnoreCase("yes");
    System.out.println("Is it night-time travel?(yes/no):");
    String isNightInput = sc.next();
    boolean isNight=isNightInput.equalsIgnoreCase("yes");
    double baseFare = 70; //constant fare
    double perkm = 30; //Rs.30 per km
    double perminute = 2.5; //Rs.2.5 per minute
    double localDiscount = 0.15;//15% discount for local
    double nightcharge = 0.20; //20% extra for night travel
    double fare= baseFare + (distance*perkm) + (time*perminute);// Fare calculation
    fare= isLocal? fare-(fare*localDiscount) : fare;// Apply discount for local
    fare= isLocal? fare+(fare*localDiscount) : fare;// Apply night surcharge
    System.out.println("----------------------------------");
    System.out.println("Final Fare : Rs." + fare);
    System.out.println("----------------------------------");
    
    }
}