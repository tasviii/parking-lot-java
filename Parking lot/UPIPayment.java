import java.util.Scanner;

class UPIPayment implements payment {
    public void paymentMethod(Vehicle vehicle, Scanner sc) {
        System.out.println("You have chosen UPI payment.");
        try {
            System.out.println("Processing payment of " + vehicle.calculateFee() + ".....");
            Thread.sleep(2000);
            System.out.println("Payment successful!");
        } catch (Exception e) {
            System.out.println("Payment unsuccessful due to: " + e.getMessage());
        }
    }
}
