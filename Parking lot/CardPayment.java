import java.util.Scanner;

class CardPayment implements payment {
    public void paymentMethod(Vehicle vehicle, Scanner sc) {
        System.out.println("You have chosen card payment.");
        System.out.print("Enter your PIN: ");
        sc.nextInt();
        try {
            System.out.println("Processing payment of " + vehicle.calculateFee() + ".....");
            Thread.sleep(2000);
            System.out.println("Payment successful!");
        } catch (Exception e) {
            System.out.println("Payment unsuccessful due to: " + e.getMessage());
        }
    }
}
