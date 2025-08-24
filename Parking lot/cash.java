import java.util.Scanner;

class cash implements payment {
    public void paymentMethod(Vehicle vehicle, Scanner sc) {
        System.out.println("You have chosen to pay in cash.");
        int actualCharge = vehicle.calculateFee();
        int userPaid = 0;

        while (true) {
            System.out.println("You need to pay " + actualCharge);
            System.out.print("Enter the amount you will pay: ");
            userPaid = sc.nextInt();

            if (userPaid < actualCharge) {
                System.out.println("Insufficient amount. Please pay at least " + actualCharge);
            } else {
                break;
            }
        }

        int change = userPaid - actualCharge;
        if (change > 0) {
            System.out.println("Here you go, your change: " + change);
        }
        System.out.println("Payment successful!");
    }
}
