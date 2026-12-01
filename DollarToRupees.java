import java.util.Scanner;

public class DollarToRupees {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount in dollars: ");
        double dollars = sc.nextDouble();

        double rupees = dollars * 82.75;
        System.out.println("Amount in rupees: ₹" + rupees);

        sc.close();
    }
}
