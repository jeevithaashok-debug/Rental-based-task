import java.util.Scanner;

public class RentalCalculator {


    public static void calculateBill(int qty, double rent, int days,int damaged, double damageCharge,double advance) {

        double totalRent = qty * rent * days;
        double damageCost = damaged * damageCharge;
        double finalAmount = totalRent + damageCost;
        double balance = finalAmount - advance;

        System.out.println("\n--- Bill Summary ---");
        System.out.println("Total Rent: " + totalRent);
        System.out.println("Damage Cost: " + damageCost);
        System.out.println("Final Amount: " + finalAmount);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Rent per item per day: ");
        double rent = sc.nextDouble();

        System.out.print("Number of days: ");
        int days = sc.nextInt();

        System.out.print("Damaged items: ");
        int damaged = sc.nextInt();

        System.out.print("Damage charge per item: ");
        double damageCharge = sc.nextDouble();

        System.out.print("Advance paid: ");
        double advance = sc.nextDouble();

        calculateBill(quantity, rent, days, damaged, damageCharge, advance);

        sc.close();
    }
}