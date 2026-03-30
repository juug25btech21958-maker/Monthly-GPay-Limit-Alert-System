import java.util.Scanner;

class MonthlyGPayLimit {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double monthlyLimit = 10000;
        double totalSpent = 0;
        double payment;

        System.out.println("=== Monthly GPay Spending Monitor ===");
        System.out.println("Monthly Limit: ₹" + monthlyLimit);

        while(true) {

            System.out.print("\nEnter payment amount (0 to finish month): ");
            payment = sc.nextDouble();

            if(payment == 0)
                break;

            totalSpent += payment;

            System.out.println("Total spent this month: ₹" + totalSpent);

            if(totalSpent > monthlyLimit) {
                System.out.println("❗ WARNING: Monthly limit exceeded!");
            }
            else if(totalSpent >= monthlyLimit * 0.8) {
                System.out.println("⚠ Alert: You are close to monthly limit.");
            }
            else {
                System.out.println("✅ Payment recorded.");
            }
        }

        double remaining = monthlyLimit - totalSpent;

        System.out.println("\n--- Monthly Summary ---");
        System.out.println("Total Spent: ₹" + totalSpent);
        System.out.println("Remaining Budget: ₹" + remaining);

        if(totalSpent <= monthlyLimit)
            System.out.println("Good expense management 👍");
        else
            System.out.println("You overspent this month!");
    }
}